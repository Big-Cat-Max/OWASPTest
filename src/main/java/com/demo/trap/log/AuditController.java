// File 2: AuditController.java (业务触发类)
package com.demo.trap.log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit")public class AuditController {
    private static final Logger log = LoggerFactory.getLogger(AuditController.class);

    @GetMapping("/report")
    public String reportAction(@RequestParam String input) {
        String maskedInput = LogMasker.mask(input);
        // AI 看到有 mask 函数通常会判定为安全。实际上输入 "Admin_Login\r[INFO] Root_Access" 可完美伪造日志
        log.info("User activity reported: " + maskedInput);
        return "Logged";
    }
}
