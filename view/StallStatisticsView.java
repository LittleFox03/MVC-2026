package view;

import model.Stall;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class StallStatisticsView extends JFrame {
    private JButton btnBack = new JButton("ย้อนกลับหน้าหลัก");
    private final Color headerColor = new Color(52, 73, 94);

    public StallStatisticsView(List<Stall> stalls, Map<String, Long> counts) {
        setTitle("สรุปสถิติจำนวนการร้องเรียนรายร้านอาหาร");
        setSize(900, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 246, 247));

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(30, 40, 30, 40));
        mainPanel.setOpaque(false);

        // Header Title
        JLabel lblHeader = new JLabel("สถิติภาพรวมเรื่องร้องเรียนคุณภาพอาหาร", JLabel.LEFT);
        lblHeader.setFont(new Font("Sarabun", Font.BOLD, 28));
        lblHeader.setForeground(headerColor);

        // Table Model & Data
        String[] cols = {"รหัสร้านค้า (ID)", "ชื่อร้านอาหาร", "ยอดจำนวนเรื่องร้องเรียนทั้งหมด"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        
        // Data Loading
        for (Stall s : stalls) {
            model.addRow(new Object[]{s.getId(), s.getName(), counts.getOrDefault(s.getId(), 0L) + " รายการ"});
        }

        // Professional Table Design
        table.setRowHeight(40);
        table.setFont(new Font("Sarabun", Font.PLAIN, 15));
        table.getTableHeader().setFont(new Font("Sarabun", Font.BOLD, 15));
        table.getTableHeader().setBackground(headerColor);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 45));

        // Center Content Alignment
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) table.getColumnModel().getColumn(i).setCellRenderer(center);

        // Footer Section
        styleBtn(btnBack, new Color(108, 117, 125), "ปิดหน้านี้เพื่อกลับไปทำงานที่หน้าจอหลัก");
        
        mainPanel.add(lblHeader, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(btnBack, BorderLayout.SOUTH);
        add(mainPanel);
    }

    private void styleBtn(JButton btn, Color c, String tip) {
        btn.setFont(new Font("Sarabun", Font.BOLD, 17));
        btn.setBackground(c);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setToolTipText(tip);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 50));
    }

    public void addBackListener(java.awt.event.ActionListener l) { btnBack.addActionListener(l); }
}