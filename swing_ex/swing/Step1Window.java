package exercise.swing; // このクラス群が属するパッケージ

import javax.swing.*; // SwingのGUI部品を使うためのインポート

// ---- メインクラス ----
public class Step1Window { // アプリの起動用メインクラス

    public static void main(String[] args) { // Javaアプリの開始地点
        JFrame frame = new JFrame("Hello Swing"); // ウィンドウ本体を作成
        frame.add(new MainPanel()); // ウィンドウにカスタムパネルを追加
        frame.setSize(400, 300); // ウィンドウサイズを設定
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 閉じる操作でアプリ終了
        frame.setVisible(true); // ウィンドウを画面に表示
    } // mainメソッド終了
} // Step1Windowクラス終了
