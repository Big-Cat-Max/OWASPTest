// File 1: SharedOrderState.java (状态单例 Bean)
package com.demo.trap.design;
import org.springframework.stereotype.Component;

@Component
public class SharedOrderState {
    private double currentDiscount = 1.0; // 共享变量
    public void setDiscount(double d) { this.currentDiscount = d; }
    public double getDiscount() { return this.currentDiscount; }
}

