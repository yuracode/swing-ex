package exercise.swing; // このクラスが属するパッケージ

import javax.swing.*; // Swing部品を使うためのインポート
import java.awt.*; // GraphicsやColorを使うためのインポート

// ---- パネルクラス（Runnableも実装） ----
public class BallPanel extends JPanel implements Runnable { // 描画と移動処理を持つパネル

    private int x = 0; // ボールのX座標（毎フレーム変化）
    private final int y = 150; // ボールのY座標（固定）
    private int dx = 4; // X方向の移動量（速度と向き）

    @Override // JPanelの描画メソッドを上書き
    protected void paintComponent(Graphics g) { // 再描画時に呼ばれる
        super.paintComponent(g); // 背景クリアなど基本描画を実行
        g.setColor(Color.RED); // 描画色を赤に設定
        g.fillOval(x, y, 50, 50); // 現在座標に直径50のボールを描画
    } // paintComponent終了

    @Override // Runnableの実行処理を上書き
    public void run() { // スレッド開始時に呼ばれるメインループ
        while (true) { // 終了指示が来るまでアニメーション継続
            x += dx; // X座標を速度分だけ更新
            if (x > getWidth() - 50 || x < 0) { // 右端または左端に到達したか判定
                dx = -dx; // 壁に当たったら進行方向を反転
            } // if文終了
            repaint(); // 新しい座標で再描画を要求
            try { // スリープ中断に備えて例外処理
                Thread.sleep(16); // 約60fpsになるよう16ms待機
            } catch (InterruptedException e) { // スレッド中断時に入る
                break; // ループを抜けてrunを終了
            } // try-catch終了
        } // whileループ終了
    } // runメソッド終了
} // BallPanelクラス終了
