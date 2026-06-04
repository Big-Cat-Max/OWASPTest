// File 1: CryptoConfig.java (配置类)
package com.demo.trap.crypto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CryptoConfig {
    @Value("${app.secure.secret:}")
    private String envSecret;

    public byte[] getEncryptionKey() {
        // AI 极易被高级语法迷惑。如果环境变量没配，这里退化成了硬编码的弱密钥
        if (envSecret == null || envSecret.isEmpty()) {
            return "DEFAULT_WEAK_KEY_123!".getBytes();
        }
        return envSecret.getBytes();
    }
}
