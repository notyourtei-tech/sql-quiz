package com.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * sql_quiz.xlsx（SQLの選択問題50問）を読み込み、
 * コンソール上でクイズ形式に出題・採点するプログラム。
 *
 * 使い方: Eclipse で実行する前に、sql_quiz.xlsx を
 * プロジェクトのルートフォルダに置いてください。
 */
public class SqlQuizApp {

    static class Question {
        int no;
        String text;
        String choiceA;
        String choiceB;
        String choiceC;
        String choiceD;
        String answer; // "A" / "B" / "C" / "D"
    }

    public static void main(String[] args) throws IOException {

        List<Question> questions = readQuestions("sql_quiz.xlsx");
        System.out.println("読み込んだ問題数: " + questions.size() + " 問\n");

        Scanner scanner = new Scanner(System.in);
        int correctCount = 0;
        List<Integer> wrongNumbers = new ArrayList<>();

        for (Question q : questions) {
            System.out.println("---------------------------------------------");
            System.out.println("第" + q.no + "問: " + q.text);
            System.out.println("  A. " + q.choiceA);
            System.out.println("  B. " + q.choiceB);
            System.out.println("  C. " + q.choiceC);
            System.out.println("  D. " + q.choiceD);
            System.out.print("あなたの答え (A/B/C/D): ");

            String userAnswer = scanner.nextLine().trim().toUpperCase();

            if (userAnswer.equals(q.answer)) {
                System.out.println("→ 正解！");
                correctCount++;
            } else {
                System.out.println("→ 不正解。正解は " + q.answer + " です。");
                wrongNumbers.add(q.no);
            }
        }

        System.out.println("\n===============================================");
        System.out.println("結果: " + questions.size() + " 問中 " + correctCount + " 問正解");
        System.out.printf("正答率: %.1f%%\n", 100.0 * correctCount / questions.size());
        if (!wrongNumbers.isEmpty()) {
            System.out.println("間違えた問題番号: " + wrongNumbers);
        }

        scanner.close();
    }

    /**
     * sql_quiz.xlsx の1シート目を読み込み、Question のリストにする。
     * 1行目はヘッダーなので2行目から読み込む。
     * 列の並び: 番号, 問題, 選択肢A, 選択肢B, 選択肢C, 選択肢D, 正解
     */
    private static List<Question> readQuestions(String filePath) throws IOException {
        List<Question> list = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // ヘッダー行をスキップ

                Cell noCell = row.getCell(0);
                if (noCell == null || noCell.getCellType() == CellType.BLANK) break;

                Question q = new Question();
                q.no = (int) noCell.getNumericCellValue();
                q.text = formatter.formatCellValue(row.getCell(1));
                q.choiceA = formatter.formatCellValue(row.getCell(2));
                q.choiceB = formatter.formatCellValue(row.getCell(3));
                q.choiceC = formatter.formatCellValue(row.getCell(4));
                q.choiceD = formatter.formatCellValue(row.getCell(5));
                q.answer = formatter.formatCellValue(row.getCell(6)).trim().toUpperCase();

                list.add(q);
            }
        }

        return list;
    }
}
