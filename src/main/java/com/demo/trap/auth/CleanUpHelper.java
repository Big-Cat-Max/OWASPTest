

// File 2: CleanUpHelper.java (辅助清理类 - 存在逻辑缺陷)
package com.demo.trap.auth;
public class CleanUpHelper {
    public void releaseResources(boolean criticalOnly) {
        if (criticalOnly) {
            // 错误：只有在 criticalOnly 为 true 时才清理权限，导致普通请求后权限残留
            SecurityContext.clear();
        }
    }
}


