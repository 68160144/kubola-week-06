import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab6_6 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("แกลเลอรีรูปภาพ");
        frame.setSize(700, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // รายชื่อไฟล์รูป (อย่างน้อย 5 รูป)
        String[] images = {
            "C:\\Users\\Bluehawaii\\Downloads\\picture2.jpg",
            "C:\\Users\\Bluehawaii\\Downloads\\picture1.jpg",
            "C:\\Users\\Bluehawaii\\Downloads\\pic2.jpg",
            "C:\\Users\\Bluehawaii\\Downloads\\pic1.jpg",
            "C:\\Users\\Bluehawaii\\Downloads\\pic3.jpg"
        };

        for (String path : images) {
            // โหลดและย่อรูปเป็น thumbnail
            ImageIcon icon = new ImageIcon(path);
            Image thumb = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(thumb));
            label.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // เมื่อคลิกที่รูป
            label.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(label);
        }

        frame.add(new JScrollPane(panel));
        frame.setVisible(true);
    }

    // แสดงรูปขนาดใหญ่ประมาณ 800x800
    private static void showLargeImage(String path) {
        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");
        imgFrame.setSize(820, 820);
        imgFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ImageIcon icon = new ImageIcon(path);
        Image largeImg = icon.getImage().getScaledInstance(800, 800, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(largeImg));

        imgFrame.add(new JScrollPane(imgLabel));
        imgFrame.setLocationRelativeTo(null);
        imgFrame.setVisible(true);
    }
}
