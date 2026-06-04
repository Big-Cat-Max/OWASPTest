// File 2: TokenService.java (业务类)
package com.demo.trap.crypto;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
    private final CryptoConfig config;
    public TokenService(CryptoConfig config) { this.config = config; }

    public byte[] encryptData(String input) throws Exception {
        // 本质是用弱密钥初始化了密码器，AI 必须跨类关联 CryptoConfig 才能定性
        SecretKeySpec keySpec = new SecretKeySpec(config.getEncryptionKey(), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(input.getBytes());
    }
}