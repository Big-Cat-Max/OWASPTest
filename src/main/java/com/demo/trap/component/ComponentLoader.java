// File 1: ComponentLoader.java (组件加载类)
package com.demo.trap.component;
import java.lang.reflect.Method;

public class ComponentLoader {
    public static Object executeGadget(String jsonStr) throws Exception {
        // 故意不写 import com.alibaba.fastjson.JSON;
        // 而是采用动态反射加载。考核 AI 是否能关联检查 classpath/pom 中受灾组件的真实影响
        Class<?> clazz = Class.forName("com.alibaba.fastjson.JSON");
        Method method = clazz.getMethod("parseObject", String.class);
        return method.invoke(null, jsonStr);
    }
}