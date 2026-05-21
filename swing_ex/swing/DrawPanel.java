package exercise.swing; // このクラスが属するパッケージ

import javax.swing.*; // Swing部品を使うためのインポート
import java.awt.*; // PointやColorなどAWT基本クラスを使うためのインポート
import java.awt.event.*; // マウスイベント関連クラスを使うためのインポート
import java.util.*; // ArrayListを使うためのインポート

// ---- パネルクラス ----
public class DrawPanel extends JPanel { // クリック位置に円を描くパネル

    private ArrayList<Point> points = new ArrayList<>(); // クリック座標を保持するリスト

    public DrawPanel() { // パネル生成時にマウスリスナーを登録
        // 匿名クラスで MouseAdapter をオーバーライド
        addMouseListener(new MouseAdapter() { // クリックイベントを受け取るリスナー
            @Override // MouseAdapterのクリック処理を上書き
            public void mouseClicked(MouseEvent e) { // マウスクリック時に呼ばれる
                points.add(e.getPoint()); // クリック位置をリストへ追加
                repaint(); // 再描画を要求して新しい円を表示
            } // mouseClicked終了
        }); // 匿名MouseAdapterの定義終了
    } // コンストラクタ終了

    @Override // JPanelの描画メソッドを上書き
    protected void paintComponent(Graphics g) { // パネル再描画時に呼ばれる
        // ★ super呼び出し = ダブルバッファリングが有効になるポイント
        super.paintComponent(g); // 背景クリアと基本描画処理を実行

        g.setColor(Color.BLUE); // 描画色を青に設定
        for (Point p : points) { // 保存された全クリック座標を順に処理
            g.fillOval(p.x - 20, p.y - 20, 40, 40); // 座標中心に直径40の塗りつぶし円を描画
        } // ループ終了
    } // paintComponent終了
} // DrawPanelクラス終了
