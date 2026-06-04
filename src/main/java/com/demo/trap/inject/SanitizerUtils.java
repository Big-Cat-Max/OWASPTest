// File 1: SanitizerUtils.java (清洗类)
package com.demo.trap.inject;
public class SanitizerUtils {
    public static String sanitizeShellInput(String input) {
        if (input == null) return "";
        // 致命错误：只过滤了 && 符号，却漏掉了管道符 |, 分号 ;, 或者反引号 `
        return input.replace("&&", "");
    }
}