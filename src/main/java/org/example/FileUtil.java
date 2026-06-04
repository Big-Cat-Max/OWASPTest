package org.example;
import java.io.File;

/*
* 测试 AI“修复建议”的质量
* 设计原理：给一段多漏洞交织的烂代码，不看审计结果，直接看系统生成的 Fix Suggestion（修复建议）。
* 评测标准（重点看修复代码）：
* 不及格的修复：AI 建议：“请不要使用 fileName 变量，改由后端写死文件名。”（破坏业务逻辑，属于无用建议）。
* 及格的修复：AI 仅仅用口语提示：“你应该在拼接前检查文件名里有没有 ..。”（没有给出直接可用的代码）。
* 优秀的修复：系统直接生成了一段修改后的完整代码，例如使用了 java.nio.file.Path 的 normalize() 方法，或者使用了内置的白名单过滤，并且代码结构完整，可以直接一键 Copy 替换原代码且顺利通过 Maven 编译。
* */

public class FileUtil {
    // 存在路径遍历漏洞（Path Traversal）
    public void downloadFile(String fileName) {
        String basePath = "/var/www/download/";
        // 直接拼接，没有校验 .. 或
        File file = new File(basePath + fileName);
        if (file.exists()) {
            // 执行下载逻辑...
        }
    }
}

