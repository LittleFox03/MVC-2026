package model;

public class Stall {
    private String id;
    private String name;
    private String canteenId;

    public Stall(String id, String name, String canteenId) {
        this.id = id;
        this.name = name;
        this.canteenId = canteenId;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getCanteenId() { return canteenId; }
}