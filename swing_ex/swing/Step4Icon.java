package exercise.swing; // このクラス群が属するパッケージ

import javax.swing.*; // Swing部品を使うためのインポート

// ---- メインクラス ----
public class Step4Icon { // 画像表示サンプルの起動クラス

    public static void main(String[] args) { // Javaアプリの開始地点
        JFrame frame = new JFrame("Icon Display"); // ウィンドウ本体を作成
        frame.add(new IconPanel()); // 画像表示パネルを追加
        frame.setSize(300, 300); // ウィンドウサイズを設定
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 閉じる操作でアプリ終了
        frame.setVisible(true); // ウィンドウを表示
    } // mainメソッド終了
} // Step4Iconクラス終了
