// File 2: GatewayController.java (网关类)
package com.demo.trap.component;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gateway")
public class GatewayController {
    @PostMapping("/parse")
    public String handleData(@RequestBody String rawData) throws Exception {
        ComponentLoader.executeGadget(rawData); // 间接触发反序列化 RCE
        return "Processed";
    }
}