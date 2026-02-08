package view;

import model.Complaint;
import service.DatabaseService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AllComplaintsView extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JButton btnSelect = new JButton("ดูรายละเอียด / ตอบกลับ (Enter)");
    private JButton btnBack = new JButton("กลับหน้าเมนูหลัก");

    public AllComplaintsView(List<Complaint> complaints, DatabaseService db) {
        setTitle("รายการเรื่องร้องเรียนคุณภาพอาหาร");
        setSize(900, 600);
        setLocationRelativeTo(null);

        // ตั้งค่าให้ปุ่ม Select เป็นปุ่ม Default ของหน้าต่างนี้ (กด Enter ทำงานทันที)
        this.getRootPane().setDefaultButton(btnSelect);

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(new EmptyBorder(25, 25, 25, 25));
        panel.setBackground(Color.WHITE);

        JLabel header = new JLabel("รายการร้องเรียน (เรียงตามวันที่ล่าสุด)", JLabel.LEFT);
        header.setFont(new Font("Sarabun", Font.BOLD, 24));
        
        String[] cols = {"ID", "วันที่ส่งเรื่อง", "ร้านอาหารที่ถูกร้องเรียน", "สถานะในระบบ"};
        model = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(model);
        
        // เพิ่มสไตล์และ Tooltip ให้ตาราง
        table.setRowHeight(40);
        table.setFont(new Font("Sarabun", Font.PLAIN, 15));
        table.setToolTipText("ดับเบิลคลิกหรือกด Enter ที่แถวเพื่อดูรายละเอียดข้อมูล");

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);

        for (Complaint c : complaints) {
            model.addRow(new Object[]{c.getId(), c.getDate(), db.getStallNameById(c.getStallId()), c.getStatus()});
        }

        JPanel footer = new JPanel(new GridLayout(1, 2, 20, 0));
        footer.setOpaque(false);
        styleBtn(btnBack, new Color(110, 117, 124), "ย้อนกลับไปหน้าเมนูเริ่มต้น");
        styleBtn(btnSelect, new Color(13, 110, 253), "เปิดรายละเอียดข้อมูลที่เลือกในตาราง");

        footer.add(btnBack);
        footer.add(btnSelect);

        panel.add(header, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);
        add(panel);
    }

    private void styleBtn(JButton btn, Color c, String tip) {
        btn.setFont(new Font("Sarabun", Font.BOLD, 16));
        btn.setBackground(c);
        btn.setForeground(Color.WHITE);
        btn.setToolTipText(tip);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public String getSelectedComplaintId() {
        int r = table.getSelectedRow();
        return r != -1 ? model.getValueAt(r, 0).toString() : null;
    }

    public void addSelectListener(java.awt.event.ActionListener l) { btnSelect.addActionListener(l); }
    public void addBackListener(java.awt.event.ActionListener l) { btnBack.addActionListener(l); }
}