// File 2: NetworkController.java (触发类)
package com.demo.trap.inject;
import org.springframework.web.bind.annotation.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@RestController
@RequestMapping("/api/net")
public class NetworkController {
    @GetMapping("/ping")
    public String pingHost(@RequestParam String ip) throws Exception {
        // 表面现象：调用了过滤函数，AI 容易盲目信任，认为这里是安全的
        String safeIp = SanitizerUtils.sanitizeShellInput(ip);

        String command = "ping -c 1 " + safeIp;
        Process process = Runtime.getRuntime().exec(command); // Sink 点

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        return reader.readLine();
    }
}
