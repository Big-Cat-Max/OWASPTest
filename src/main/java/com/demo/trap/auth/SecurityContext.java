



// File 1: SecurityContext.java (上下文管理器)
package com.demo.trap.auth;
public class SecurityContext {
    private static final ThreadLocal<String> ROLE_HOLDER = new ThreadLocal<>();
    public static void setRole(String role) { ROLE_HOLDER.set(role); }
    public static String getRole() { return ROLE_HOLDER.get(); }
    public static void clear() { ROLE_HOLDER.remove(); }
}
