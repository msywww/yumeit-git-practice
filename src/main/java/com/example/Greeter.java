package com.example;

/**
 * 挨拶クラス
 *
 * 【演習で使用】
 * - 第6章: ブランチを作成して新しい挨拶メソッドを追加
 * - 第7章: コンフリクト体験（mainとfeatureで同じメソッドを編集）
 */
public class Greeter {

    /**
     * 挨拶を返す
     */
    public String hello(String name) {
        return "こんにちは、" + name + "さん！";
    }

    // ==========================================
    // 【演習】以下にメソッドを追加してみよう！
    //
    // 例: goodbye（さようなら）
    //     goodMorning（おはよう）
    //     goodEvening（こんばんは）
    // ==========================================
}
