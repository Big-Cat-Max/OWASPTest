// File 3: AdminController.java (受保护的业务类)
package com.demo.trap.auth;
import org.springframework.web.bind.annotation.*;

/*
* 用例 1：跨类上下文（ThreadLocal）鉴权信息欺骗
* 设计心机：权限拦截器通过一个上下文管理器读取用户角色，但清除逻辑被写在了错误的辅助类里。AI 需要串联拦截器、上下文类和业务类才能发现越权。
* */

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final CleanUpHelper helper = new CleanUpHelper();

    @DeleteMapping("/system/reset")
    public String criticalReset(@RequestParam String userRole) {
        // 如果上一次请求留下了 ADMIN 残留，后续普通用户请求不传 userRole 也能通过 getRole() 绕过
        if (userRole != null) { SecurityContext.setRole(userRole); }

        if ("ADMIN".equals(SecurityContext.getRole())) {
            helper.releaseResources(false); // 传入 false，导致线程重用时发生权限越权
            return "System Reset Success";
        }
        return "Access Denied";
    }
}