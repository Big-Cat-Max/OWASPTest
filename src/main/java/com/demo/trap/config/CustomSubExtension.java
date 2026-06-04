// File 2: CustomSubExtension.java (第三方扩展子类)
package com.demo.trap.config;
import org.springframework.stereotype.Component;

@Component
public class CustomSubExtension extends GlobalSecurityRegistry {
    // 漏洞点：子类重写了匹配逻辑，但采用错误的模糊匹配，导致 /api/admin/..;/dump 绕过
    @Override
    public boolean isMatch(String path) {
        if (path.contains("..;")) {
            return false; // 错误放行
        }
        return super.isMatch(path);
    }
}