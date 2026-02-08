package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainMenuView extends JFrame {
    private JButton btnList = new JButton("1. รายการร้องเรียนทั้งหมด");
    private JButton btnStats = new JButton("2. สถิติร้านอาหาร");
    private final Font sarabunBold = new Font("Sarabun", Font.BOLD, 22);
    private final Font sarabunNormal = new Font("Sarabun", Font.PLAIN, 16);

    public MainMenuView() {
        setTitle("Food Quality Management System (Exit Exam 2026)");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(250, 251, 252));

        JLabel title = new JLabel("ระบบติดตามคุณภาพอาหารโรงอาหารมหาวิทยาลัย", SwingConstants.CENTER);
        title.setFont(new Font("Sarabun", Font.BOLD, 36));
        title.setForeground(new Color(44, 62, 80));
        title.setBorder(new EmptyBorder(60, 0, 30, 0));

        JPanel btnPanel = new JPanel(new GridLayout(2, 1, 25, 25));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(new EmptyBorder(0, 220, 100, 220));

        styleMainButton(btnList, new Color(0, 105, 217), "คลิกเพื่อดูรายการเรื่องร้องเรียนและตอบกลับข้อมูล");
        styleMainButton(btnStats, new Color(33, 136, 56), "คลิกเพื่อดูสรุปสถิติจำนวนการร้องเรียนของแต่ละร้าน");

        btnPanel.add(btnList);
        btnPanel.add(btnStats);

        add(title, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
    }

    private void styleMainButton(JButton btn, Color bgColor, String tip) {
        btn.setFont(new Font("Sarabun", Font.BOLD, 20));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setToolTipText(tip); // เพิ่ม Tooltip
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void addListListener(ActionListener l) { btnList.addActionListener(l); }
    public void addStatsListener(ActionListener l) { btnStats.addActionListener(l); }
}