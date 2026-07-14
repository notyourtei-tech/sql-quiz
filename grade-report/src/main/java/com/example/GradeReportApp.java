package com.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * このプログラムは students.xlsx (成績表) を読み込み、
 * 表の中のデータについていくつかの質問に答えます。
 *
 * 使い方: Eclipse でこのクラスを実行する前に、
 * students.xlsx をプロジェクトのルートフォルダに置いてください。
 */
public class GradeReportApp {

    // 1件分の生徒データを表すクラス
    static class Student {
        String id;
        String name;
        int japanese;
        int math;
        int english;

        int total() {
            return japanese + math + english;
        }

        double average() {
            return total() / 3.0;
        }
    }

    public static void main(String[] args) throws IOException {

        String filePath = "students.xlsx";
        List<Student> students = readStudents(filePath);

        System.out.println("========== 成績データ読み込み結果 ==========");
        for (Student s : students) {
            System.out.printf("%s %s : 国語=%d 数学=%d 英語=%d 合計=%d 平均=%.1f%n",
                    s.id, s.name, s.japanese, s.math, s.english, s.total(), s.average());
        }

        // ---- 問題1: 各科目の平均点・最高点・最低点は? ----
        System.out.println("\n---- 問題1: 各科目の平均点・最高点・最低点 ----");
        printSubjectStats("国語", students.stream().mapToInt(s -> s.japanese).toArray());
        printSubjectStats("数学", students.stream().mapToInt(s -> s.math).toArray());
        printSubjectStats("英語", students.stream().mapToInt(s -> s.english).toArray());

        // ---- 問題2: 合計点が一番高い生徒は誰か? ----
        Student top = students.stream().max((a, b) -> Integer.compare(a.total(), b.total())).orElse(null);
        System.out.println("\n---- 問題2: 合計点が最も高い生徒 ----");
        if (top != null) {
            System.out.printf("%s（%s） 合計 %d 点%n", top.name, top.id, top.total());
        }

        // ---- 問題3: 合格(平均60点以上)・不合格の人数は? ----
        long passCount = students.stream().filter(s -> s.average() >= 60).count();
        long failCount = students.size() - passCount;
        System.out.println("\n---- 問題3: 合格・不合格人数 ----");
        System.out.println("合格: " + passCount + "人, 不合格: " + failCount + "人");

        // ---- 問題4: クラス全体の平均点は? ----
        double classAverage = students.stream().mapToDouble(Student::average).average().orElse(0);
        System.out.println("\n---- 問題4: クラス全体の平均点 ----");
        System.out.printf("%.2f 点%n", classAverage);
    }

    private static void printSubjectStats(String subject, int[] scores) {
        int max = java.util.Arrays.stream(scores).max().orElse(0);
        int min = java.util.Arrays.stream(scores).min().orElse(0);
        double avg = java.util.Arrays.stream(scores).average().orElse(0);
        System.out.printf("%s: 平均=%.1f 最高=%d 最低=%d%n", subject, avg, max, min);
    }

    /**
     * students.xlsx の「成績表」シートを読み込み、Student のリストにする。
     * 1行目はヘッダーなので2行目から読み込む。
     */
    private static List<Student> readStudents(String filePath) throws IOException {
        List<Student> list = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // ヘッダー行をスキップ

                Cell idCell = row.getCell(0);
                if (idCell == null || idCell.getCellType() == CellType.BLANK) break; // データ終了

                Student s = new Student();
                s.id = idCell.getStringCellValue();
                s.name = row.getCell(1).getStringCellValue();
                s.japanese = (int) row.getCell(2).getNumericCellValue();
                s.math = (int) row.getCell(3).getNumericCellValue();
                s.english = (int) row.getCell(4).getNumericCellValue();

                list.add(s);
            }
        }

        return list;
    }
}
