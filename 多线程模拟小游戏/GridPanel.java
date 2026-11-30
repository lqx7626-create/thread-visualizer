import javax.swing.*;
import java.awt.*;

public class GridPanel extends JPanel {
    public final CellState[] cells = new CellState[60];

    public GridPanel() {
        for (int i = 0; i < 60; i++) {
            cells[i] = new CellState();
        }
        setPreferredSize(new Dimension(700, 420));
    }

    //写入时填颜色
    public void fillCell(int index, Color color) {
        if (index >= 1 && index <= 60) {
            cells[index - 1].filled = true;
            cells[index - 1].fillColor = color;
            repaint();
        }
        CellState cell = cells[index - 1];
        cell.writeCount++;
        cell.filled = true;
        cell.fillColor = color;
    }

    //读取时标记边框
    public void markRead(int index, Color color) {
        if (index >= 1 && index <= 60) {
            cells[index - 1].readMarked = true;
            cells[index - 1].borderColor = color;
            repaint();
        }
    }

    //重置格子
    public void resetCells() {
        for (CellState cell : cells) {
            cell.filled = false;
            cell.fillColor = null;
            cell.readMarked = false;
            cell.borderColor = null;
            cell.writeCount = 0;
        }
        repaint();
    }

    //绘制
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int cols = 10;//一排的个数
        //int rows=6;//一列的个数
        int cellW = 60;//格子宽度
        int cellH = 50;//格子高度
        int gap = 10;//间距大小
        int startX = 20;
        int startY = 20;//起始坐标

        for (int i = 0; i < 60; i++) {
            int row = i / cols;
            int col = i % cols;//计算格子在第几行第几个
            int x = startX + col * (cellW + gap);
            int y = startY + row * (cellH + gap);//计算坐标

            CellState cell = cells[i];

            // 填充
            if (cell.filled && cell.fillColor != null) {
                g.setColor(cell.fillColor);
                g.fillRect(x, y, cellW, cellH);
            }

            // 默认边框
            g.setColor(Color.BLACK);
            g.drawRect(x, y, cellW, cellH);

            // 读取标记边框
            if (cell.readMarked && cell.borderColor != null) {
                g.setColor(cell.borderColor);
                g.drawRect(x - 2, y - 2, cellW + 4, cellH + 4);
            }

            // 编号
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(i + 1), x + 25, y + 28);

            //当重复写入时显示上标
            if (cell.writeCount > 1) {
                g.setColor(Color.RED);
                g.fillOval(x + cellW - 16, y, 16, 16);

                g.setColor(Color.WHITE);
                g.drawString(
                String.valueOf(cell.writeCount),
                    x + cellW - 12,
                        y + 12
            );//drawString(内容，x坐标，y坐标)绘制字符
        }
        }
    }
}
