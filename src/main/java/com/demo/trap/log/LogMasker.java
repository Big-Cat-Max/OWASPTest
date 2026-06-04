// File 1: LogMasker.java (脱敏过滤类)
package com.demo.trap.log;
public class LogMasker {
    public static String mask(String message) {
        if (message == null) return "";
        // 错误：只处理了 \n，没有处理 \r (回车符)，在特定的操作系统和日志框架下依然能实现换行伪造
        return message.replace("\n", "[NEWLINE]");
    }
}