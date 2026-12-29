# SQL Quiz · SQL 四选一练习

[English](README.md)  ·  [日本語](README.ja.md)  ·  **简体中文**

用日语在终端里练习 SQL。程序从 Excel 读取 50 道四选一题，每答一题立即反馈，最后给出正确率和错题编号。换题时只要改表格，无需修改 Java 代码。

[测验源码](grade-report/src/main/java/com/example/SqlQuizApp.java)　·　Java 11 · Apache POI · Maven

## 试答第一题

第一题问怎样选取表中的所有列。输入小写 `a` 并回车，程序会将它转成 `A`，显示 `→ 正解！`。如果答错，程序会显示正确选项，并把题号加入复习列表。

[题库](grade-report/sql_quiz.xlsx)涵盖查询、连接、事务和范式等内容。程序按选项字母判分，无需搭建数据库。

## 运行方式

准备支持 Java 11 的 JDK 和 Maven。在同时包含 `pom.xml` 和 `sql_quiz.xlsx` 的目录下运行。

```sh
git clone https://github.com/notyourtei-tech/sql-quiz.git
cd sql-quiz
cd grade-report
mvn compile exec:java "-Dexec.mainClass=com.example.SqlQuizApp"
```

使用 Eclipse 时，将 `grade-report` 导入为已有 Maven 项目，再以 Java 应用程序方式运行 `SqlQuizApp`。另有[日文课程说明](grade-report/README.md)。

## 题库如何读取

[`readQuestions`](grade-report/src/main/java/com/example/SqlQuizApp.java) 使用 Apache POI 打开第一个工作表，跳过表头并读取单元格的显示值。七列按以下顺序排列。

| A | B | C–F | G |
|---|---|---|---|
| 数字题号 | 题干 | 四个选项 | 正确选项 A–D |

遇到空题号时，程序会停止读取。想做一套短测验，可以复制题库，把最后一道目标题之后的第一个题号清空，至少保留一道题。
