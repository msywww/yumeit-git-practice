# Git Practice - 練習用Javaプロジェクト

夢キャリIT Git学習カリキュラムの練習用リポジトリです。

## このリポジトリの使い方

1. このリポジトリを **Fork** して、自分のアカウントにコピーしてください
2. Fork したリポジトリを `git clone` でローカルにダウンロードしてください
3. カリキュラムの各章の指示に従って、このプロジェクトで練習してください

## プロジェクト構成

```
yumeit-git-practice/
├── README.md              ← このファイル
├── .gitignore             ← Git管理対象外の設定
├── src/
│   └── main/java/com/example/
│       ├── App.java       ← メインクラス
│       ├── Calculator.java ← 計算機クラス
│       └── Greeter.java   ← 挨拶クラス
└── exercises/
    ├── exercise1.md       ← 演習1: 基本操作
    ├── exercise2.md       ← 演習2: ブランチとマージ
    └── exercise3.md       ← 演習3: チーム開発の流れ
```

## 実行方法

```bash
cd src/main/java
javac com/example/App.java
java com.example.App
```

## カリキュラム対応表

| 章 | 練習内容 |
|---|---|
| 第4章 | App.java を編集して add → commit を体験 |
| 第5章 | Calculator.java でコミット履歴・差分を確認 |
| 第6章 | ブランチを作成して Greeter.java に機能を追加 |
| 第7章 | コンフリクトを発生させてマージを体験 |
| 第8章 | このリポジトリを Fork → clone → push |
| 第9章 | Issue → PR → レビュー → マージの流れ |
