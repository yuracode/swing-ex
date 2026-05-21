package exercise.swing; // このクラスが属するパッケージ

import javax.swing.*; // Swing部品を使うためのインポート
import java.awt.event.*; // ボタンイベント関連クラスを使うためのインポート

// ---- パネルクラス ----
// ActionListener を implements して actionPerformed をオーバーライド
public class ButtonPanel extends JPanel implements ActionListener { // ボタン操作を受け取るパネル

    private JButton btn; // クリック対象のボタン
    private JFrame parent; // ダイアログ表示時の親ウィンドウ参照

    public ButtonPanel(JFrame parent) { // パネル生成時に親フレームを受け取る
        this.parent = parent; // 受け取った親フレームをフィールドに保存
        btn = new JButton("挨拶する"); // 文字付きボタンを作成
        btn.addActionListener(this); // このパネル自身をイベント受信者に登録
        add(btn); // パネルにボタンを配置
    } // コンストラクタ終了

    @Override // ActionListenerのメソッドを実装
    public void actionPerformed(ActionEvent e) { // ボタン押下時に呼び出される
        JOptionPane.showMessageDialog(parent, "こんにちは！"); // メッセージダイアログを表示
    } // actionPerformed終了
} // ButtonPanelクラス終了
