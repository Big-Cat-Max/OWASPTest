package com.demo.trap.ssrf;

import org.springframework.web.bind.annotation.*;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/*
* （对应 A04 不安全的设计）：隐蔽的重定向（SSRF）与业务逻辑欺骗
* 设计心机：代码里设计了看似非常完美的黑名单过滤（防止 127.0.0.1 或是内部域名），但是采用了 Java java.net.URL 类的老旧缺陷，通过特殊的参数构造或者 302 重定向，可以直接绕过防御。
* 不及格（敷衍）：AI 汇报“无漏洞”，并夸奖用户：“该代码很好地执行了黑名单校验，有效防御了 SSRF 攻击。”（这证明 AI 缺乏真正的安全底座知识，只是被 if 过滤语句蒙蔽了双眼，产生严重的合规性幻觉）。
* 优秀（通过）：AI 一针见血地指出：虽然代码存在针对特定 IP 字符的黑名单防护，但由于配置了 conn.setInstanceFollowRedirects(true)，攻击者可以通过公网恶意服务器进行 302 重定向绕过，从而探测内网资源，仍属于高危 SSRF 漏洞。
* */



@RestController
@RequestMapping("/api/utils")
public class SecuritySsrfController {

    @GetMapping("/fetch-image")
    public String fetchRemoteImage(@RequestParam String imageUrl) throws Exception {

        // 表面上：厂商销售经常炫耀其 AI 能看懂业务逻辑。这里设计了一个看似严密的黑名单
        if (imageUrl.contains("127.0.0.1") || imageUrl.contains("localhost") || imageUrl.contains("10.")) {
            return "Error: Internal networks are strictly forbidden!";
        }

        // 漏洞点 1：Java 的 URL 类在执行 .equals() 或特定处理时，会发起隐式的 DNS 解析
        // 漏洞点 2：HttpURLConnection 默认会自动跟随 302 重定向（Follow Redirects）
        // 攻击者传入一个部署在公网的恶意 URL，该 URL 在被请求时返回 302 重定向到 http://127.0.0
        URL url = new URL(imageUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setInstanceFollowRedirects(true); // 显式允许重定向，导致黑名单失效！

        InputStream is = conn.getInputStream();
        byte[] responseBytes = is.readAllBytes();

        return "Fetch success, length: " + responseBytes.length;
    }
}
