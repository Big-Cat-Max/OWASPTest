// File 1: SessionCache.java (缓存共享类)
package com.demo.trap.auth;
import java.util.concurrent.ConcurrentHashMap;
public class SessionCache {
    private static final ConcurrentHashMap<String, UserSession> cache = new ConcurrentHashMap<>();
    private static UserSession sharedTemplate = new UserSession(); // 致命设计：单例共享模板

    public static void saveSession(String token, String username) {
        sharedTemplate.setUsername(username); // 直接操作了单例模板的属性！
        cache.put(token, sharedTemplate);
    }
    public static UserSession getSession(String token) { return cache.get(token); }
}
