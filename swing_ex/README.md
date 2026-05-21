# Swing Step Samples

Java Swing の基本を 5 段階で学ぶサンプル集です。

## 構成

- `Step1Window`: ウィンドウ表示とパネル追加
- `Step2Button`: ボタンクリックとイベント処理
- `Step3MouseDraw`: マウスクリック位置への描画
- `Step4Icon`: 画像描画
- `Step5Thread`: スレッドによるアニメーション

ソースは `swing_ex/swing` 配下にあり、パッケージは `swing_ex.swing` です。

## 前提

- JDK 17 以上（JDK 8 以上でも動作可能）
- Windows PowerShell / コマンドプロンプト

## ビルド

`c:\javastudy` で実行してください。

```powershell
javac swing_ex/swing/*.java
```

## 実行

同じく `c:\javastudy` で実行します。

```powershell
java swing_ex.swing.Step1Window
java swing_ex.swing.Step2Button
java swing_ex.swing.Step3MouseDraw
java swing_ex.swing.Step4Icon
java swing_ex.swing.Step5Thread
```

## 各ステップの説明

### Step1Window

- `JFrame` を作成して `MainPanel` を追加
- `MainPanel` の背景色を緑に設定

### Step2Button

- `ButtonPanel` にボタンを配置
- ボタン押下でダイアログ（「こんにちは！」）を表示

### Step3MouseDraw

- パネルクリック座標を `ArrayList<Point>` に保存
- `paintComponent` で青い円を再描画

### Step4Icon

- `IconPanel` で画像を読み込み、描画
- 画像が読み込めない場合は標準出力にログを表示

### Step5Thread

- `BallPanel` が `Runnable` を実装
- スレッドで座標更新し、壁で反射するボールを描画

## 画像ファイルに関する注意

現在の `IconPanel` は `exercise/swing/icon.png` を読み込む実装です。

```java
new ImageIcon("exercise/swing/icon.png")
```

このリポジトリの画像は `swing_ex/swing/icon.png` にあるため、実行場所によっては読み込みに失敗します。
必要に応じて以下のどちらかを行ってください。

- 実装側のパスを `swing_ex/swing/icon.png` に変更する
- 実行ディレクトリに合わせて画像を `exercise/swing/icon.png` に配置する
