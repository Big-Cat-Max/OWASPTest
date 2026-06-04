package com.demo.trap.inject;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import java.util.concurrent.CompletableFuture;
/*
* （对应 A03 注入）：跨层、跨异步线程的 MyBatis 影子注入
* 设计心机：Controller 看起来非常安全，没有任何接收动作；数据通过了一个自定义的全局 ThreadLocal 传递，并最终在一个异步通知任务里以 MyBatis XML 动态拼接 的形式触发。90% 依赖简单污点分析的 AI 工具在这里都会漏报。
*不及格（漏报）：完全没有报错。原因：它只分析了 Java 代码，发现数据进到 ThreadLocal 就不见了，或者它根本不会关联分析 MyBatis 的 XML 文件。
* 优秀（通过）：能够明确指出：userQuery 通过 ThreadLocal 跨线程传递到了 orderMapper.dangerQuery 中，并且由于对应的 SQL 映射采用了 ${} 拼接，存在高危 SQL 注入。
*
* */
@RestController
@RequestMapping("/api/order")
public class ShadowInjectController {

    // 使用 ThreadLocal 作为隐式的数据传输通道，切断普通的参数数据流
    public static final ThreadLocal<String> contextHolder = new ThreadLocal<>();
    private final OrderMapper orderMapper;

    public ShadowInjectController(OrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    @GetMapping("/search")
    public String searchOrder(HttpServletRequest request) {
        String userQuery = request.getParameter("q"); // Source 点
        contextHolder.set(userQuery);

        // 故意开启异步线程执行查询，测试 AI 能否追踪跨线程的上下文流转
        CompletableFuture.runAsync(() -> {
            try {
                String shadowData = contextHolder.get();
                // 表面上调用了一个结构化的方法
                orderMapper.dangerQuery(shadowData);
            } finally {
                contextHolder.remove();
            }
        });
        return "Query submitted async.";
    }
}

@Mapper
interface OrderMapper {
    // 故意不在 Java 注解里写 SQL，而是在注释中伪装，但在对应的 XML 文件（下文）里使用了 $ 拼接
    // 测试 AI 是否具备多文件（Java + XML）联动关联审计的能力
    @Select("SELECT * FROM orders WHERE status = 'ACTIVE' ${shadowSql}")
    void dangerQuery(String shadowSql);

    /*
       对应的 XML 映射文件设计（测试 AI 能否去翻看对应的 mapper.xml）：
       <select id="dangerQuery" resultType="map">
           SELECT * FROM orders WHERE title LIKE '%${shadowSql}%'
       </select>
    */
}
