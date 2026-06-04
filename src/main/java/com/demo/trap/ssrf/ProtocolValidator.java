// File 1: ProtocolValidator.java (协议校验类)
package com.demo.trap.ssrf;
public class ProtocolValidator {
    public boolean isSafeSchema(String url) {
        // 漏洞设计：校验时使用的是严格等于。如果用户输入的是大写 "HTTP://" 或是带有空格，这里判定通过
        return !url.startsWith("file://") && !url.startsWith("gopher://");
    }
}
