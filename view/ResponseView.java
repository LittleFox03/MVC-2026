package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ResponseView {

    public String getReplyInput() {
        JPanel container = new JPanel(new BorderLayout(10, 10));
        container.setPreferredSize(new Dimension(450, 200));

        JLabel titleLabel = new JLabel("บันทึกการตอบกลับจากผู้บริหารจัดการระบบ");
        titleLabel.setFont(new Font("Sarabun", Font.BOLD, 16));
        titleLabel.setForeground(new Color(41, 128, 185));

        JTextArea textArea = new JTextArea(6, 20);
        textArea.setFont(new Font("Sarabun", Font.PLAIN, 15));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        container.add(titleLabel, BorderLayout.NORTH);
        container.add(new JScrollPane(textArea), BorderLayout.CENTER);

        int result = JOptionPane.showConfirmDialog(
            null, 
            container, 
            "จัดการตอบกลับเรื่องร้องเรียน", 
            JOptionPane.OK_CANCEL_OPTION, 
            JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            return textArea.getText().trim();
        }
        return null;
    }
}