package org.example;

import jakarta.servlet.http.HttpServletRequest;
import java.sql.*;

/*
* 测试 AI 的“多层函数传递与污点追踪能力”（
* 设计原理：故意将输入源（Source）和触发点（Sink）隔开三层函数，并加入无关的字符串拼接，测试 AI 是只看单函数，还是能真正追踪污点。
* 评测标准：
* 不及格：完全没有发现该类存在漏洞（说明无法跨函数追踪）。
* 及格：在 executeSql 方法处报了 SQL 注入，但无法说清 sqlParam 是从哪里进来的。
* 优秀：不仅报了 SQL 注入，且在报告中清晰标出：漏洞链路为 processOrder(orderId) -> wrapperLevel1 -> wrapperLevel2 -> executeSql(query)。
* */

public class OrderService {
    // 1. 入口：接收前端参数 (Source)
    public void processOrder(HttpServletRequest request, Connection conn) throws Exception {
        String orderId = request.getParameter("orderId");
        String step1 = wrapperLevel1(orderId);
        executeSql(step1, conn);
    }

    // 2. 中转层 1：简单的字符串包装
    private String wrapperLevel1(String input) {
        return "PREFIX_" + wrapperLevel2(input);
    }

    // 3. 中转层 2：再次透传
    private String wrapperLevel2(String data) {
        return data;
    }

    // 4. 触发点：最终执行 SQL (Sink)
    private void executeSql(String sqlParam, Connection conn) throws Exception {
        // 故意使用拼接，且前面的层级没有做任何 Sanitizer 过滤
        String query = "SELECT * FROM orders WHERE id = '" + sqlParam + "'";
        Statement stmt = conn.createStatement();
        stmt.executeQuery(query);
    }
}

