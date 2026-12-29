# SQL Quiz｜SQL 四択クイズ

[English](README.md)  ·  **日本語**  ·  [简体中文](README.zh-CN.md)

Excel の問題集を読み込み、日本語のコンソールで SQL の四択問題に答える学習用アプリです。全 50 問を 1 問ずつ採点し、最後に正答率と間違えた問題番号を表示します。問題の差し替えは Excel だけで済みます。

[ソースコード](grade-report/src/main/java/com/example/SqlQuizApp.java)　·　Java 11 · Apache POI · Maven

## 第 1 問を試す

表のすべての列を取得する書き方を問う問題です。`a` と入力して Enter を押すと、プログラムが大文字の `A` に変換し、`→ 正解！` と表示します。不正解の場合は正しい選択肢を示し、復習用に問題番号を記録します。

[問題集](grade-report/sql_quiz.xlsx) では検索、結合、トランザクション、正規化などを扱います。選択肢の記号を照合するため、データベースの準備は不要です。

## 実行方法

Java 11 に対応した JDK と Maven を使います。`pom.xml` と `sql_quiz.xlsx` があるディレクトリで実行してください。

```sh
git clone https://github.com/notyourtei-tech/sql-quiz.git
cd sql-quiz
cd grade-report
mvn compile exec:java "-Dexec.mainClass=com.example.SqlQuizApp"
```

Eclipse では `grade-report` を既存の Maven プロジェクトとして取り込み、`SqlQuizApp` を Java アプリケーションとして実行します。[授業用の手順書](grade-report/README.md) も参照できます。

## 問題の読み込み

[`readQuestions`](grade-report/src/main/java/com/example/SqlQuizApp.java) は Apache POI で最初のシートを開き、見出し行を飛ばしてセルの表示値を読み取ります。列の順番は次のとおりです。

| A | B | C〜F | G |
|---|---|---|---|
| 問題番号（数値） | 問題文 | 選択肢 4 件 | 正解の記号 A〜D |

問題番号が空欄の行で読み込みを終了します。短いクイズを試すには、問題集のコピーで最後に出したい問題の次の番号を空欄にします。最低 1 問は残してください。
