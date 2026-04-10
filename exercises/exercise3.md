# 演習3: チーム開発の流れ（GitHub）

## 目標
Issue → ブランチ → PR → レビュー → マージの実務フローを体験する

## 前提
- このリポジトリを Fork して自分のアカウントにコピー済みであること
- Fork したリポジトリを clone 済みであること

## 課題

### 課題3-1: Issue を作成する
1. GitHub の自分の Fork リポジトリを開く
2. 「Issues」タブ →「New issue」
3. 以下の内容で作成

   **タイトル**: Calculator に割り算メソッドを追加する

   **本文**:
   ```
   ## やること
   - [ ] Calculator.java に divide メソッドを追加
   - [ ] App.java で割り算の動作確認を追加
   - [ ] 0除算の場合のエラーハンドリングを追加

   ## 完了条件
   - divide メソッドが正しく動作する
   - 0で割った場合にエラーメッセージが表示される
   ```

### 課題3-2: ブランチを作成して実装する
1. ブランチを作成
   ```bash
   git switch -c feature/divide
   ```

2. `Calculator.java` に以下を追加
   ```java
   public int divide(int a, int b) {
       if (b == 0) {
           System.out.println("エラー: 0で割ることはできません");
           return 0;
       }
       return a / b;
   }
   ```

3. `App.java` の演習コメント部分に以下を追加
   ```java
   System.out.println("割り算: 10 / 3 = " + calc.divide(10, 3));
   System.out.println("割り算: 10 / 0 = " + calc.divide(10, 0));
   ```

4. コミットして push
   ```bash
   git add .
   git commit -m "Calculator に割り算メソッドを追加 (#1)"
   git push -u origin feature/divide
   ```

### 課題3-3: プルリクエストを作成する
1. GitHub でリポジトリを開く
2. 「Compare & pull request」をクリック
3. 以下の内容で PR を作成

   **タイトル**: Calculator に割り算メソッドを追加

   **本文**:
   ```
   ## 概要
   Issue #1 に対応し、Calculator に割り算メソッドを追加しました。

   ## 変更内容
   - Calculator.java に divide メソッドを追加
   - 0除算時のエラーハンドリングを実装
   - App.java に動作確認コードを追加

   ## テスト方法
   App.java を実行して、割り算の結果が正しく表示されることを確認

   Closes #1
   ```

### 課題3-4: PR をマージする
1. 「Files changed」タブで変更内容を確認
2. 「Merge pull request」→「Confirm merge」
3. 「Delete branch」でリモートブランチを削除
4. ローカルも整理
   ```bash
   git switch main
   git pull
   git branch -d feature/divide
   ```

### 課題3-5: 確認
- [ ] Issue #1 が自動的にクローズされている
- [ ] main ブランチに divide メソッドが含まれている
- [ ] リモートの feature/divide ブランチが削除されている

## チャレンジ（余裕がある人向け）
- 余り（modulo）メソッドも同じフローで追加してみよう
- PR にレビューコメントを書いてみよう
- コミットメッセージを日本語と英語の両方で書いてみよう
