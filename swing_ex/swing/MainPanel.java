package exercise.swing; // このクラスが属するパッケージ

import javax.swing.*; // JPanelを使うためのインポート
import java.awt.*; // Colorを使うためのインポート

// ---- パネルクラス ----
public class MainPanel extends JPanel { // 背景色を設定するだけのカスタムパネル

    public MainPanel() { // パネル生成時に呼ばれるコンストラクタ
        setBackground(Color.GREEN); // パネルの背景色を緑に設定
    } // コンストラクタ終了
} // MainPanelクラス終了
