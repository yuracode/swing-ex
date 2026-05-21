package exercise.swing; // このクラスが属するパッケージ

import javax.swing.*; // Swing部品を使うためのインポート
import java.awt.*; // ImageやGraphicsを使うためのインポート

// ---- パネルクラス ----
public class IconPanel extends JPanel { // 画像を表示するカスタムパネル

    private Image img; // 描画対象の画像オブジェクト

    public IconPanel() { // パネル生成時に画像を読み込む
        // 実行ディレクトリが C:\javastudy でも参照できるように明示パスにする
        ImageIcon icon = new ImageIcon("exercise/swing/icon.png"); // ファイルからアイコンを読み込み
        img = icon.getImage(); // ImageIconからImageを取り出して保持
        if (icon.getIconWidth() <= 0 || icon.getIconHeight() <= 0) { // 読み込み失敗を簡易判定
            System.out.println("icon load failed: exercise/swing/icon.png"); // 失敗時に原因追跡用ログを出力
        } // if文終了
    } // コンストラクタ終了

    @Override // JPanelの描画メソッドを上書き
    protected void paintComponent(Graphics g) { // 再描画時に呼ばれる
        super.paintComponent(g); // 背景クリアなど基本描画を実行
        g.drawImage(img, 50, 50, 50, 29, this); // 画像を指定位置とサイズで描画
    } // paintComponent終了
} // IconPanelクラス終了
