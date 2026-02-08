package model;

public class Canteen {
    private String id;
    private String name;
    private String location;

    // Constructor
    public Canteen(String id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
}