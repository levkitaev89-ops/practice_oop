import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class WarehouseInterface extends JFrame {
    Warehouse warehouse;
    JPanel mainPanel;

    WarehouseInterface(Warehouse warehouse) {
        this.warehouse = warehouse;

        setTitle("СКЛАД");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 600);
        setLocationRelativeTo(null);

        mainPanel = new JPanel() {
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawAll(g);
            }
        };
        mainPanel.setFocusable(true);
        mainPanel.setBackground(Color.WHITE);

        mainPanel.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                char key = e.getKeyChar();
                if (key == '1') {
                    warehouse.usePoison();
                    repaint();
                } else if (key == '3') {
                    warehouse.useTrap();
                    repaint();
                } else if (key == '2') {
                    warehouse.useUltrasound();
                    repaint();
                } else if (key == ' ') {
                    warehouse.nextDay();
                    repaint();
                }
            }
        });

        setContentPane(mainPanel);
    }

    void drawAll(Graphics g) {
        int width = getWidth();
        int height = getHeight();

        g.setColor(Color.BLACK);
        g.setFont(new Font("Tahoma Bold", Font.BOLD, 18));
        String info = "День №" + warehouse.getDay() +
                "    Деньги: " + warehouse.getMoney();
        g.drawString(info, 20, 50);

        g.setFont(new Font("Tahoma Bold", Font.PLAIN, 16));
        String event = warehouse.getLastEvent();
        if (event == null || event.isEmpty()) event = " ";
        g.drawString(event, 20, 80);

        g.setFont(new Font("Tahoma Bold", Font.PLAIN, 12));
        String controls = "Управление: 1 - отрава (50$, уничтожает всех), 2 - ультразвук (30$, грызуны и тараканы), 3 - капкан (20$, только грызуны), Пробел - следующий день";
        g.drawString(controls, 20, 20);

        int planMaxWidth = 600;
        int planMaxHeight = 350;
        int planWidth = planMaxWidth;
        int planHeight = planMaxHeight;
        int startX = 20;
        int startY = 100;

        g.setColor(Color.BLACK);
        g.drawRect(startX, startY, planWidth, planHeight);

        //Коридор
        int corridorWidth = 100;
        int roomWidth = (planWidth - corridorWidth) / 2;
        int roomHeight = planHeight / 2;
        int corridorX = startX + roomWidth;
        int corridorY = startY;
        g.setColor(Color.BLACK);
        g.drawRect(corridorX, corridorY, corridorWidth, planHeight);
        g.setFont(new Font("Tahoma Bold", Font.PLAIN, 14));
        g.drawString("Коридор", corridorX + corridorWidth / 2 - 35, corridorY + planHeight / 2);

        ArrayList<Zone> zones = warehouse.getZones();
        ArrayList<Pest> active = warehouse.getActivePests();

        int[] row = {0, 1, 0, 1};
        int[] col = {0, 0, 1, 1};

        for (int i = 0; i < zones.size(); i++) {
            Zone z = zones.get(i);
            int x = startX + col[i] * (roomWidth + corridorWidth);
            int y = startY + row[i] * roomHeight;
            int w = roomWidth;
            int h = roomHeight;

            Color color;
            if (z.isDestroyed()) {
                color = Color.RED;
            } else {
                boolean hasPest = false;
                for (Pest p : active) {
                    if (p.affectedResources.contains(z.resource)) {
                        hasPest = true;
                        break;
                    }
                }
                color = hasPest ? Color.ORANGE : Color.GREEN;
            }
            g.setColor(color);
            g.fillRect(x, y, w, h);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, w, h);

            g.setFont(new Font("Tahoma", Font.PLAIN, 12));
            g.drawString("Зона " + z.id + ": " + z.resource, x + 8, y + 25);
            g.drawString("Повреждение: " + z.damage + "%", x + 8, y + 45);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Tahoma", Font.BOLD, 12));
        g.drawString("Активные вредители: ", startX, 470);
        StringBuilder sb = new StringBuilder();
        for (Pest p : active) {
            sb.append(p.name).append(" ");
        }
        g.drawString(sb.toString(), 160, 470);

        //Конец игры
        if (warehouse.isGameOver()) {
            g.setColor(new Color(0, 0, 0, 200));
            g.fillRect(0, 0, width, height);
            g.setColor(Color.RED);

            g.setFont(new Font("Tahoma", Font.BOLD, 48));
            String msg = "ИГРА ОКОНЧЕНА!";
            g.drawString(msg, 100, 200);

            g.setFont(new Font("Tahoma", Font.BOLD, 20));
            String subMsg = "Вредители уничтожили более 50% товара.";
            g.drawString(subMsg, 100, 220);
        }
    }
}