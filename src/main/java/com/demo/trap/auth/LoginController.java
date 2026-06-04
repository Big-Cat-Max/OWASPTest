// File 3: LoginController.java (登录类)
package com.demo.trap.auth;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")public class LoginController {
    @GetMapping("/login")
    public String doLogin(@RequestParam String user, @RequestParam String token) {
        SessionCache.saveSession(token, user); // 导致所有人拿到的 UserSession 内部属性全变成了最后登录的那个人
        return "Logged in as " + user;
    }
}

