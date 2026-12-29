# SQL Quiz

**English**  ·  [日本語](README.ja.md)  ·  [简体中文](README.zh-CN.md)

Practice SQL in a Japanese-language terminal quiz. Answer 50 multiple-choice questions, get feedback after each answer and finish with a score and a list of question numbers to revisit. You can edit the questions in Excel without changing the Java code.

[Quiz source](grade-report/src/main/java/com/example/SqlQuizApp.java)　·　Java 11 · Apache POI · Maven

## One round

The first question asks which expression selects every column in a table. Type `a` and press Enter. The program normalizes the input to `A` and prints `→ 正解！`. An incorrect answer reveals the correct letter and saves the question number for review.

The [workbook](grade-report/sql_quiz.xlsx) covers queries, joins, transactions and normalization. The quiz checks answer letters and requires no SQL server.

## Run from the project directory

Use a JDK compatible with Java 11 and Maven. The working directory must contain both `pom.xml` and `sql_quiz.xlsx`.

```sh
git clone https://github.com/notyourtei-tech/sql-quiz.git
cd sql-quiz
cd grade-report
mvn compile exec:java "-Dexec.mainClass=com.example.SqlQuizApp"
```

In Eclipse, import `grade-report` as an existing Maven project and run `SqlQuizApp` as a Java application. See the [Japanese setup guide](grade-report/README.md).

## How the reader works

[`readQuestions`](grade-report/src/main/java/com/example/SqlQuizApp.java) opens the first sheet with Apache POI, skips the header and formats each cell for display. Use these seven columns in order.

| A | B | C–F | G |
|---|---|---|---|
| Numeric ID | Question | Four choices | Correct letter A–D |

A blank ID ends the import. To try a shorter quiz, use a copy of the workbook and clear the first ID after the last question you want to keep. Leave at least one question.
