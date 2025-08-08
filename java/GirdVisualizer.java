import javax.swing.*;
import java.awt.*;

class GridVisualizer extends JPanel {
    private int[][] grid; // grid[x][y] = 0 空 / 1 占用 / 2 某机器人

    public GridVisualizer(int[][] grid) {
        this.grid = grid;
        this.setPreferredSize(new Dimension(600, 600)); // 可调大小
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int rows = grid.length;
        int cols = grid[0].length;
        int cellSize = 600 / rows;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // 设置颜色
                if (grid[i][j] == 0) {
                    g.setColor(Color.WHITE);
                } else if (grid[i][j] == 1) {
                    g.setColor(Color.GRAY);
                } else {
                    g.setColor(Color.ORANGE); // 比如机器人轨迹
                }
                g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);

                // 边框
                g.setColor(Color.BLACK);
                g.drawRect(j * cellSize, i * cellSize, cellSize, cellSize);
            }
        }
    }

    public void updateGrid(int[][] newGrid) {
        this.grid = newGrid;
        repaint();
    }
}
