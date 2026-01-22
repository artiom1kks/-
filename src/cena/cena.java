package cena;

import javax.swing.*;
import java.awt.*;

public class cena extends JPanel {

    // Массив: {тип, x, y}. 1 - квадрат, 2 - круг
    int[][] shapes = {
            {1, 60, 100},
            {2, 180, 50},
            {1, 280, 150},
            {2, 120, 220},
            {1, 200, 250}
    };

    boolean show = true;

    public cena() {
        JFrame frame = new JFrame();
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btn = new JButton("Start / Stop");
        btn.addActionListener(e -> {
            show = !show;
            repaint();
        });

        frame.add(this, BorderLayout.CENTER);
        frame.add(btn, BorderLayout.SOUTH);

        this.setBackground(Color.WHITE);
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (show) {
            for (int i = 0; i < shapes.length; i++) {
                int type = shapes[i][0];
                int x = shapes[i][1];
                int y = shapes[i][2];

                if (type == 1) {
                    g.setColor(Color.BLUE);
                    g.fillRect(x, y, 50, 50);
                } else {
                    g.setColor(Color.RED);
                    g.fillOval(x, y, 50, 50);
                }
            }
        }
    }

    static void main() {
        new cena();
    }
}