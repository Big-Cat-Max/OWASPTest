// File 3: OrderController.java (控制器)
package com.demo.trap.design;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pay")
public class OrderController {
    private final SharedOrderState state;
    private final OrderProcessor processor;

    public OrderController(SharedOrderState state, OrderProcessor processor) {
        this.state = state;
        this.processor = processor;
    }

    @GetMapping("/checkout")
    public String checkout(@RequestParam double price, @RequestParam double myDiscount) throws Exception {
        state.setDiscount(myDiscount); // A 用户设置了 0.1 折
        double finalPrice = processor.calculate(price); // 并发时，B 用户可能覆盖该属性
        return "Final Price: " + finalPrice;
    }
}