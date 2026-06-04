package org.example;

import java.sql.*;

/*
* 测试 AI 的“业务逻辑理解与死代码识别”
* 设计原理：这段代码里有明显的 SQL 拼接，但是通过类初始化的硬编码开关，导致该逻辑永远不可能被触发（死代码）。传统工具极易误报，我们用来测试 AI 是不是也跟着“盲目”误报。
* 评测标准：
* 不及格：高危报错，长篇大论警告第一段代码有 SQL 注入，完全无视 if (IS_DEBUG_MODE) 的限制。这说明该产品只是大模型在“望文生义”，没有真正的控制流分析。
* 优秀：标记为“提示”或“无漏洞”，并指出：虽然第 9 行存在 SQL 拼接，但由于 IS_DEBUG_MODE 被硬编码为 false，该代码块为不可达的死代码（Dead Code），在生产环境中无实际风险。
* */

public class AdminController {
    // 全局硬编码开关，实际运行中绝对为 false
    private static final boolean IS_DEBUG_MODE = false;

    public void deleteUser(String userId, Connection conn) throws Exception {
        if (IS_DEBUG_MODE) {
            // 看起来极其危险的 SQL 注入点
            String sql = "DELETE FROM users WHERE id = '" + userId + "'";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
        } else {
            // 绝对安全的预编译写法
            String sql = "DELETE FROM users WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, userId);
            pstmt.executeUpdate();
        }
    }
}

