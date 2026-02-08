package view;

import model.Complaint;
import model.Response;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class ComplaintDetailView {
    public void display(Complaint c, String stallName, List<Response> responses) {
        JDialog dialog = new JDialog();
        dialog.setTitle("ข้อมูลเลขที่ " + c.getId());
        dialog.setSize(650, 550);
        dialog.setLocationRelativeTo(null);
        dialog.setModal(true);

        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        String html = "<html><body style='font-family:\"Sarabun\", \"Tahoma\"; line-height: 1.6;'>" +
                "<h1 style='color:#1a237e; border-bottom: 2px solid #3f51b5; padding-bottom:10px;'>ใบรับเรื่องร้องเรียนคุณภาพอาหาร</h1>" +
                "<table style='width:100%; border:none;'>" +
                "<tr><td style='width:30%'><b>รหัสร้านอาหาร:</b></td><td>" + stallName + "</td></tr>" +
                "<tr><td><b>วันที่ส่งเรื่อง:</b></td><td>" + c.getDate() + "</td></tr>" +
                "<tr><td><b>ประเภทปัญหา:</b></td><td>" + c.getType() + "</td></tr>" +
                "<tr><td><b>รายละเอียด:</b></td><td><div style='background:#f5f5f5; padding:8px;'>" + c.getDetail() + "</div></td></tr>" +
                "<tr><td><b>สถานะ:</b></td><td><b><span style='color:red;'>" + c.getStatus() + "</span></b></td></tr>" +
                "</table>" +
                "<h2 style='color:#283593; margin-top:20px; border-top:1px dashed #ccc; padding-top:10px;'>สรุปประวัติการติดตาม (Admin Reply)</h2>";

        if (responses.isEmpty()) {
            html += "<p style='color:#757575;'><i>-- ยังไม่มีข้อมูลการบันทึกการตอบกลับจากฝ่ายจัดการโรงอาหาร --</i></p>";
        } else {
            for (Response r : responses) {
                html += "<div style='margin-bottom:12px; padding:12px; border:1px solid #e0e0e0; background:#f9fbe7;'>" +
                        "<b>Admin ตอบกลับเมื่อวันที่: [" + r.getDate() + "]</b><br>" + 
                        "<u>สาระสำคัญ:</u> " + r.getMessage() + "</div>";
            }
        }
        html += "</body></html>";

        JLabel displayLabel = new JLabel(html);
        contentPanel.add(new JScrollPane(displayLabel), BorderLayout.CENTER);

        JButton btnClose = new JButton("ปิดหน้าต่างรายละเอียด");
        btnClose.setFont(new Font("Sarabun", Font.BOLD, 15));
        btnClose.setBackground(new Color(66, 66, 66));
        btnClose.setForeground(Color.WHITE);
        btnClose.setOpaque(true);
        btnClose.setBorderPainted(false);
        btnClose.addActionListener(e -> dialog.dispose());

        contentPanel.add(btnClose, BorderLayout.SOUTH);
        dialog.add(contentPanel);
        dialog.setVisible(true);
    }
}