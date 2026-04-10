package com.example;

/**
 * Git練習用メインクラス
 *
 * このファイルを編集して、Gitの基本操作を練習しましょう。
 */
public class App {
    public static void main(String[] args) {
        System.out.println("=== Git Practice ===");
        System.out.println("こんにちは！Git学習を始めましょう！");
        System.out.println();

        // 計算機の動作確認
        Calculator calc = new Calculator();
        System.out.println("足し算: 3 + 5 = " + calc.add(3, 5));
        System.out.println("引き算: 10 - 4 = " + calc.subtract(10, 4));
        System.out.println();

        // 挨拶の動作確認
        Greeter greeter = new Greeter();
        System.out.println(greeter.hello("太郎"));

        // ==========================================
        // 【演習】ここに自分のコードを追加してみよう！
        // ==========================================
    }
}
