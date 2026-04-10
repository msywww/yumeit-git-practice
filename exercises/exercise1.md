# 演習1: Git基本操作

## 目標
add → commit → log の基本操作を体験する

## 課題

### 課題1-1: Calculator に掛け算メソッドを追加
1. `src/main/java/com/example/Calculator.java` を開く
2. 以下のメソッドを追加する
   ```java
   public int multiply(int a, int b) {
       return a * b;
   }
   ```
3. 変更をステージングしてコミットする
   ```bash
   git add src/main/java/com/example/Calculator.java
   git commit -m "Calculator に掛け算メソッドを追加"
   ```

### 課題1-2: App.java で掛け算を呼び出す
1. `App.java` の演習コメント部分に以下を追加
   ```java
   System.out.println("掛け算: 4 * 6 = " + calc.multiply(4, 6));
   ```
2. コミットする
   ```bash
   git add src/main/java/com/example/App.java
   git commit -m "App に掛け算の動作確認を追加"
   ```

### 課題1-3: コミット履歴を確認する
```bash
git log --oneline
```
2つのコミットが表示されれば成功！

## チャレンジ（余裕がある人向け）
- 割り算（divide）メソッドも追加してみよう
- `git diff` で変更内容を確認してからコミットしてみよう
