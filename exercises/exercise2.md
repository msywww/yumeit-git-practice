# 演習2: ブランチとマージ

## 目標
ブランチを作成して機能を追加し、マージとコンフリクト解消を体験する

## 課題

### 課題2-1: ブランチを作成して新機能を追加
1. 新しいブランチを作成して切り替える
   ```bash
   git switch -c feature/greeting
   ```
2. `Greeter.java` に以下のメソッドを追加
   ```java
   public String goodbye(String name) {
       return "さようなら、" + name + "さん！またね！";
   }
   ```
3. コミットする
   ```bash
   git add src/main/java/com/example/Greeter.java
   git commit -m "Greeter に goodbye メソッドを追加"
   ```

### 課題2-2: main にマージする
1. main ブランチに戻る
   ```bash
   git switch main
   ```
2. feature/greeting ブランチをマージする
   ```bash
   git merge feature/greeting
   ```
3. ブランチを削除する
   ```bash
   git branch -d feature/greeting
   ```

### 課題2-3: コンフリクトを体験する
1. main で `Greeter.java` の `hello` メソッドを編集
   ```java
   public String hello(String name) {
       return "Hello, " + name + "!";  // 英語に変更
   }
   ```
   ```bash
   git add .
   git commit -m "hello を英語に変更"
   ```

2. 新しいブランチを作成して、同じ箇所を別の内容に変更
   ```bash
   git switch -c feature/formal-greeting
   ```
   ※ まず main の変更を一旦戻してから編集してください
   ```bash
   git switch main
   ```
   先ほどの変更はmainに入っているので、mainから新ブランチを切ります。
   ```bash
   git switch -c feature/formal-greeting
   ```
   `Greeter.java` の `hello` メソッドを編集：
   ```java
   public String hello(String name) {
       return name + "様、いらっしゃいませ。";  // 丁寧語に変更
   }
   ```
   ```bash
   git add .
   git commit -m "hello を丁寧語に変更"
   ```

3. main に戻ってマージ → コンフリクト発生！
   ```bash
   git switch main
   git merge feature/formal-greeting
   ```

4. コンフリクトを解消してコミット
   - エディタでファイルを開き、`<<<<<<<` と `>>>>>>>` を解消
   - どちらの変更を残すか判断する
   ```bash
   git add .
   git commit -m "コンフリクトを解消: hello メソッドの修正をマージ"
   ```

## チャレンジ（余裕がある人向け）
- `git log --oneline --graph` でマージの履歴を確認してみよう
- goodMorning / goodEvening メソッドもブランチを分けて追加してみよう
