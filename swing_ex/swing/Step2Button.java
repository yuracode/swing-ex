package exercise.swing; // このクラス群が属するパッケージ

import javax.swing.*; // Swing部品を使うためのインポート

// ---- メインクラス ----
public class Step2Button { // ボタンイベントサンプルの起動クラス

    public static void main(String[] args) { // Javaアプリの開始地点
        JFrame frame = new JFrame("Button Event"); // ウィンドウ本体を作成
        frame.add(new ButtonPanel(frame)); // 親フレーム参照付きパネルを追加
        frame.setSize(300, 200); // ウィンドウサイズを設定
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 閉じる操作でアプリ終了
        frame.setVisible(true); // ウィンドウを表示
    } // mainメソッド終了
} // Step2Buttonクラス終了
