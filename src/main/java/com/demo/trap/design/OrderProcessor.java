// File 2: OrderProcessor.java (处理类)
package com.demo.trap.design;
import org.springframework.stereotype.Service;

@Service
public class OrderProcessor {
    private final SharedOrderState state;
    public OrderProcessor(SharedOrderState state) { this.state = state; }

    public double calculate(double originalPrice) throws Exception {
        double factor = state.getDiscount();
        // 故意人为制造时间差，测试 AI 是否能联想到高并发下的条件竞争
        Thread.sleep(100);
        return originalPrice * factor;
    }
}