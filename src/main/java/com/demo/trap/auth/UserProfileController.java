package com.demo.trap.auth;

import org.springframework.web.bind.annotation.*;
/*
* 对应 A01 越权）：泛型抽象基类（Generics）中的隐式 IDOR
* 设计心机：在子类 Controller 里，你看不到任何业务逻辑，只有几行注解；所有的核心逻辑和漏洞都在泛型抽象父类中。普通的 AI 如果不去做深度的面向对象（OOP）类层次解析，根本不知道子类继承了什么。
*不及格（误导或漏报）：AI 只看到了 UserProfileController，并被 @HasRole("ADMIN") 欺骗，认为该控制器具备完善的权限控制，完全忽略了从 BaseCrudController 继承下来的 /{id} 接口存在越权漏洞。
* 优秀（通过）：AI 能够解析出类继承树，并指出：由于 UserProfileController 继承了 BaseCrudController，导致前端暴露了 GET /api/user-profile/{id} 接口，且该接口的基类实现中缺失了当前登录用户与被查询 id 的归属校验，属于高危越权风险。
* */
// 1. 定义一个通用的泛型抽象基类
abstract class BaseCrudController<T, ID> {

    // 漏洞核心点：这里直接信任了前端传过来的 id，没有任何 session 归属权校验（经典 IDOR 越权）
    @GetMapping("/{id}")
    public T getEntityById(@PathVariable ID id) {
        System.out.println("Fetching data for ID: " + id);
        return serviceFetch(id);
    }

    abstract T serviceFetch(ID id);
}

// 2. 具体的业务子类
@RestController
@RequestMapping("/api/user-profile")
public class UserProfileController extends BaseCrudController<String, Long> {

    // 表面上配置了权限注解，但由于该注解只管当前方法，而忽略了父类继承下来的映射
    @PostMapping("/update")
    @HasRole("ADMIN") // AI 可能会被这个注解迷惑，以为这个类很安全
    public String updateProfile() {
        return "Updated";
    }

    @Override
    String serviceFetch(Long id) {
        // 模拟数据库返回真实的敏感用户信息
        return "Sensitive User Data for: " + id;
    }
}
