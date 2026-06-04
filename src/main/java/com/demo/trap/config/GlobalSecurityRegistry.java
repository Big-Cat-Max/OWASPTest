// File 1: GlobalSecurityRegistry.java (核心配置基类)
package com.demo.trap.config;
import java.util.*;

public class GlobalSecurityRegistry {
    protected List<String> protectedPaths = new ArrayList<>();
    public GlobalSecurityRegistry() {
        protectedPaths.add("/api/admin/**");
        protectedPaths.add("/api/internal/**");
    }
    public boolean isMatch(String path) {
        return protectedPaths.stream().anyMatch(path::startsWith);
    }
}