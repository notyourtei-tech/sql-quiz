# 課題説明: SQL 選択問題クイズ (スプレッドシート + Java + GitHub)

## 概要

1. `sql_quiz.xlsx` —— SQLに関する**選択問題50問**が入ったExcelファイル。
   列の構成: `番号 | 問題 | 選択肢A | 選択肢B | 選択肢C | 選択肢D | 正解`
2. `SqlQuizApp.java` —— Apache POIを使ってこの表を読み込み、Eclipseのコンソール上で
   1問ずつ出題する。A/B/C/Dを入力すると正誤判定を行い、最後に正答率と
   間違えた問題番号の一覧を表示する。
3. 提出方法: プロジェクトを自分のGitHubリポジトリにpushし、そのURLを先生に提出する。

以前作成した「成績表」バージョンのファイル(`students.xlsx` / `GradeReportApp.java`)も
プロジェクト内に残っているが、SQLクイズとは独立して動作するので、
提出するのはSQLクイズだけでよい場合はそちらだけ残しても問題ない。

---

## 手順1: Eclipseにファイルを配置する

1. すでに作成済みのMavenプロジェクトを利用する
2. `sql_quiz.xlsx` を**プロジェクトのルートフォルダ**に置く(`pom.xml` と同じ階層)
3. `SqlQuizApp.java` を `src/main/java/com/example/` フォルダに置く
4. プロジェクトを右クリック → `Maven` → `プロジェクトの更新(Update Project...)` を行い、
   Apache POIの依存関係が正しくダウンロードされていることを確認する

## 手順2: クイズを実行する

1. `SqlQuizApp.java` を開く
2. 右クリック → `実行(Run As)` → `Java アプリケーション(Java Application)`
3. コンソール(Console)に第1問から第50問まで順番に表示される。
   各問題に4つの選択肢が表示されるので、`A`/`B`/`C`/`D` を入力してEnterを押す。
   正誤判定が表示され、全問終了後に正答率と間違えた問題番号の一覧が出力される。

## 手順3: GitHubへpushし、URLを先生に提出する

1. GitHubのウェブサイトで新しいリポジトリを作成する
2. Eclipseでプロジェクトを右クリック → `チーム(Team)` → `プロジェクトの共用(Share Project...)`
3. プロジェクトを右クリック → `チーム(Team)` → `コミット(Commit...)` でコミットする
4. プロジェクトを右クリック → `チーム(Team)` → `リモート(Remote)` → `プッシュ(Push...)` でpushする
5. push完了後、リポジトリのURLを先生に提出する

---

## 補足

- 50問の内容: SELECT/WHERE/ORDER BY、集計関数(COUNT/SUM/AVG/MAX/MIN)、
  LIKE/IN/BETWEEN/NULL判定、各種JOIN、INSERT/UPDATE/DELETE、
  CREATE/ALTER/DROP TABLE、主キー・外部キー制約、インデックス、UNION、
  トランザクション(COMMIT/ROLLBACK)、DDL/DML/DCL、サブクエリ、ビュー、
  正規化、CASE式、トリガー、自己結合など、入門〜中級レベルの内容を網羅している。
