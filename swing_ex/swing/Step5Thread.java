package exercise.swing; // このクラス群が属するパッケージ

import javax.swing.*; // Swing部品を使うためのインポート

// ---- メインクラス ----
public class Step5Thread { // スレッドアニメーションサンプルの起動クラス

    public static void main(String[] args) { // Javaアプリの開始地点
        JFrame frame = new JFrame("Thread Ball"); // ウィンドウ本体を作成
        BallPanel panel = new BallPanel(); // ボール描画パネルを作成
        frame.add(panel); // ウィンドウにパネルを追加
        frame.setSize(500, 400); // ウィンドウサイズを設定
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 閉じる操作でアプリ終了
        frame.setVisible(true); // ウィンドウを表示

        // パネル自身をスレッドとして起動
        Thread t = new Thread(panel); // panelのrunを実行するスレッドを作成
        t.start(); // スレッドを開始してアニメーション開始
    } // mainメソッド終了
} // Step5Threadクラス終了
