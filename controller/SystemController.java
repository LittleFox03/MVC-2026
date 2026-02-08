package controller;

import model.*;
import service.DatabaseService;
import view.*;

import javax.swing.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class SystemController {

    private final DatabaseService db;
    private final MainMenuView mainView;

    public SystemController() {
        this.db = new DatabaseService();
        this.mainView = new MainMenuView();
    }

    public void start() {
        mainView.setVisible(true);

        mainView.addListListener(e -> {
            mainView.setVisible(false);
            openComplaintsListPage();
        });

        mainView.addStatsListener(e -> {
            mainView.setVisible(false);
            openStallStatsPage();
        });
    }

    private void openComplaintsListPage() {
        // Business Rule
        db.complaints.sort(Comparator.comparing(Complaint::getDate).reversed());

        AllComplaintsView listPage = new AllComplaintsView(db.complaints, db);

        listPage.addBackListener(e -> {
            listPage.dispose();
            mainView.setVisible(true);
        });

        listPage.addSelectListener(ev -> {
            String selectedId = listPage.getSelectedComplaintId();
            if (selectedId == null) {
                JOptionPane.showMessageDialog(listPage, "กรุณาเลือกรายการที่ต้องการในตารางก่อน!");
                return;
            }
            handleComplaintInteraction(selectedId, listPage);
        });

        listPage.setVisible(true);
    }

    private void handleComplaintInteraction(String id, AllComplaintsView listPage) {
        Complaint target = db.complaints.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (target == null) return;

        refreshAndShowDetail(target);

        String confirmMsg = (target.getStatus().equals("ดำเนินการแล้ว")) 
                            ? "รายการนี้ดำเนินการแล้ว ต้องการตอบกลับเพิ่มเติมหรือไม่?" 
                            : "ต้องการตอบกลับรายการนี้เพื่อดำเนินการหรือไม่?";

        int confirmReply = JOptionPane.showConfirmDialog(null, 
                confirmMsg, "จัดการเรื่องร้องเรียน", JOptionPane.YES_NO_OPTION);

        if (confirmReply == JOptionPane.YES_OPTION) {
            String msg = new ResponseView().getReplyInput();

            if (msg != null && !msg.trim().isEmpty()) {
                
                Response newRes = new Response(target.getId(), LocalDate.now().toString(), msg);
                db.responses.add(newRes);
                
                target.setStatus("ดำเนินการแล้ว");

                db.saveComplaints();
                db.saveResponses();

                JOptionPane.showMessageDialog(null, "บันทึกข้อมูลและอัปเดตสถานะสำเร็จ!");
                
                refreshAndShowDetail(target);
                
                listPage.dispose();
                openComplaintsListPage();
            }
        }
    }

    private void refreshAndShowDetail(Complaint target) {
        String stallName = db.getStallNameById(target.getStallId());
        
        List<Response> updatedResponses = db.responses.stream()
                .filter(r -> r.getComplaintId().equals(target.getId()))
                .collect(Collectors.toList());

        new ComplaintDetailView().display(target, stallName, updatedResponses);
    }

    private void openStallStatsPage() {
        Map<String, Long> counts = calculateStatsMap();
        StallStatisticsView statsView = new StallStatisticsView(db.stalls, counts);

        statsView.addBackListener(e -> {
            statsView.dispose();
            mainView.setVisible(true);
        });

        statsView.setVisible(true);
    }

    private Map<String, Long> calculateStatsMap() {
        Map<String, Long> map = new HashMap<>();
        for (Complaint c : db.complaints) {
            map.put(c.getStallId(), map.getOrDefault(c.getStallId(), 0L) + 1);
        }
        return map;
    }
}