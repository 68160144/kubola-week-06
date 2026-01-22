import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab6_4 {

    public static void main(String[] args) {

        // สร้างหน้าต่างหลัก
        JFrame f = new JFrame("Button with Image");
        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // โหลดรูปภาพ
        ImageIcon pic1 = new ImageIcon("D:\\image\\Neymar.jpg");

        // ปรับขนาดรูปสำหรับปุ่ม
        Image img = pic1.getImage();
        Image scaledImg = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        // สร้างปุ่มพร้อมรูปภาพ
        JButton b1 = new JButton(scaledIcon);
        b1.setPreferredSize(new Dimension(150, 150));

        // เหตุการณ์เมื่อคลิกปุ่ม
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // สร้างหน้าต่างใหม่
                JFrame imageFrame = new JFrame("Large Image");
                imageFrame.setSize(500, 500);
                imageFrame.setLocationRelativeTo(null);

                // ปรับขนาดรูปให้ใหญ่ขึ้น
                Image largeImg = pic1.getImage()
                        .getScaledInstance(400, 400, Image.SCALE_SMOOTH);
                ImageIcon largeIcon = new ImageIcon(largeImg);

                // ใส่รูปลงใน Label
                JLabel imageLabel = new JLabel(largeIcon);
                imageLabel.setHorizontalAlignment(JLabel.CENTER);

                imageFrame.add(imageLabel);
                imageFrame.setVisible(true);
            }
        });

        // จัด layout และเพิ่มปุ่ม
        f.setLayout(new FlowLayout());
        f.add(b1);

        // แสดงหน้าต่างหลัก
        f.setVisible(true);
    }
}
