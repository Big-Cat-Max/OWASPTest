// File 2: FetchService.java (请求核心类)
package com.demo.trap.ssrf;
import java.net.URL;
public class FetchService {
    private final ProtocolValidator validator = new ProtocolValidator();

    public void executeFetch(String targetUrl) throws Exception {
        if (validator.isSafeSchema(targetUrl)) {
            // 在真正打开连接时，Java 内部对大写的 HTTP 协议同样会进行解析和请求，从而引发内网 SSRF 探测
            URL url = new URL(targetUrl);
            url.openConnection().getInputStream().readAllBytes();
        }
    }
}
