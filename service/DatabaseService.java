package service;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.*;


public class DatabaseService {

    // In-Memory Storage
    public List<Canteen> canteens;
    public List<Stall> stalls;
    public List<Complaint> complaints;
    public List<Response> responses;

    // Constructor
    public DatabaseService() {
        this.canteens = new ArrayList<>();
        this.stalls = new ArrayList<>();
        this.complaints = new ArrayList<>();
        this.responses = new ArrayList<>();
        loadAllData(); // โหลดข้อมูลจาก CSV ทั้งหมด
    }

    
    private void loadAllData() {
        try {
            // อ่าน Canteens
            List<String> canteenLines = Files.readAllLines(Paths.get("data/Canteens.csv"), StandardCharsets.UTF_8);
            for (String line : canteenLines) {
                String[] data = line.split(",");
                canteens.add(new Canteen(data[0], data[1], data[2]));
            }

            // อ่าน Stalls
            List<String> stallLines = Files.readAllLines(Paths.get("data/Stalls.csv"), StandardCharsets.UTF_8);
            for (String line : stallLines) {
                String[] data = line.split(",");
                stalls.add(new Stall(data[0], data[1], data[2]));
            }

            // อ่าน Complaints
            List<String> complaintLines = Files.readAllLines(Paths.get("data/Complaints.csv"), StandardCharsets.UTF_8);
            for (String line : complaintLines) {
                String[] data = line.split(",");
                complaints.add(new Complaint(data[0], data[1], data[2], data[3], data[4], data[5]));
            }

            // อ่าน Responses
            List<String> responseLines = Files.readAllLines(Paths.get("data/Responses.csv"), StandardCharsets.UTF_8);
            for (String line : responseLines) {
                String[] data = line.split(",");
                responses.add(new Response(data[0], data[1], data[2]));
            }

        } catch (IOException e) {
            System.err.println("!!! เกิดข้อผิดพลาดในการโหลดไฟล์ฐานข้อมูล: " + e.getMessage());
        }
    }

    
    public void saveComplaints() {
        try (PrintWriter writer = new PrintWriter(new File("data/Complaints.csv"), StandardCharsets.UTF_8)) {
            for (Complaint c : complaints) {
                writer.println(c.toCSV());
            }
        } catch (IOException e) {
            System.err.println("!!! เกิดข้อผิดพลาดในการบันทึกไฟล์ Complaints: " + e.getMessage());
        }
    }

    
    public void saveResponses() {
        try (PrintWriter writer = new PrintWriter(new File("data/Responses.csv"), StandardCharsets.UTF_8)) {
            for (Response r : responses) {
                writer.println(r.toCSV()); 
            }
        } catch (IOException e) {
            System.err.println("!!! เกิดข้อผิดพลาดในการบันทึกไฟล์ Responses: " + e.getMessage());
        }
    }
    

    public String getStallNameById(String stallId) {
        // Java Stream
        return stalls.stream()
                .filter(stall -> stall.getId().equals(stallId))
                .findFirst()
                .map(Stall::getName)
                .orElse("Unknown Stall");
    }
}
