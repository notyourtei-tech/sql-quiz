# 作业说明: SQL 選択問題クイズ (スプレッドシート + Java + GitHub)

## 这次做的东西

1. `sql_quiz.xlsx` —— 一个 Excel 表格,里面是 **50 道 SQL 相关的选择题**,全部是日语,格式是:
   `番号 | 問題 | 選択肢A | 選択肢B | 選択肢C | 選択肢D | 正解`
2. `SqlQuizApp.java` —— 用 Apache POI 读取这个表格,在 Eclipse 的控制台(Console)里逐题出题,
   让你输入 A/B/C/D 作答,自动判断对错,最后统计正确率、列出答错的题号。
3. 提交:把项目推送到你自己的 GitHub 仓库,**把仓库链接交给老师**就行(这一步需要你自己在
   自己电脑上完成,因为需要你自己的 GitHub 账号登录)。

之前那版"学生成绩表"的文件(`students.xlsx` / `GradeReportApp.java`)也还在项目里,
两套程序互不影响,老师如果只要交一个,你可以只留 SQL 这一个。

---

## 第一步: 在 Eclipse 里放好文件

1. 沿用之前建好的 Maven 项目(如果还没建,参考下面"从零开始建项目")
2. 把 `sql_quiz.xlsx` 放在**项目根目录**(和 `pom.xml` 同一层)
3. 把 `SqlQuizApp.java` 放到 `src/main/java/com/example/` 目录下
4. 右键项目 → `Maven` → `Update Project...`,确保 Apache POI 依赖已下载好

### 从零开始建项目(如果还没建过)

`File` → `New` → `Other...` → `Maven Project` → 勾选 `Create a simple project` →
Group Id: `com.example`,Artifact Id: `grade-report` → `Finish`,然后把 `pom.xml` 覆盖进去。

## 第二步: 运行小测验

1. 打开 `SqlQuizApp.java`
2. 右键 → `Run As` → `Java Application`
3. 控制台会依次显示第1题到第50题,每题4个选项,输入 `A`/`B`/`C`/`D` 后按回车,
   程序会告诉你对不对,做完全部50题后显示总正确率和答错的题号列表

如果老师要求的不是"边做边判分"这种交互式的,而是"一次性打印所有题目和答案对照",
告诉我一声,我可以把 `SqlQuizApp.java` 改成那种批量输出的版本(改起来很快)。

## 第三步: 推送到 GitHub,把链接交给老师

1. 在 GitHub 网站上新建一个仓库(比如 `sql-quiz`),不要勾选自动生成 README
2. 在 Eclipse 里,右键项目 → `Team` → `Share Project...` → 选 `Git` → `Create`
3. 右键项目 → `Team` → `Commit...`,写提交说明(比如"添加SQL选择题小测验"),点 `Commit`
4. 右键项目 → `Team` → `Remote` → `Push...`,填入仓库地址
   (形如 `https://github.com/你的用户名/sql-quiz.git`),登录后推送
5. 推送成功后,复制仓库的 GitHub 网址(比如 `https://github.com/你的用户名/sql-quiz`),
   把这个链接交给老师

---

## 备注

- 50 道题涵盖: SELECT/WHERE/ORDER BY、聚合函数(COUNT/SUM/AVG/MAX/MIN)、
  LIKE/IN/BETWEEN/NULL 判断、各种 JOIN、INSERT/UPDATE/DELETE、
  CREATE/ALTER/DROP TABLE、主键外键约束、索引、UNION、事务(COMMIT/ROLLBACK)、
  DDL/DML/DCL、子查询、视图、正规化、CASE式、触发器、自己结合等,难度是入门到中级。
- 如果想调整题目难度、数量,或者换成别的科目(不是SQL),告诉我具体要求,我可以重新生成。
