package com.example.transportcostcomparator;

public class Transport {
    private String mode;
    private String type;
    private double distancePerDay;
    private double costPerKm;
    private int travelDays;

    public Transport(String mode, String type, double distancePerDay,
                     double costPerKm, int travelDays) {
        this.mode = mode;
        this.type = type;
        this.distancePerDay = distancePerDay;
        this.costPerKm = costPerKm;
        this.travelDays = travelDays;
    }

    public String getMode() { return mode; }
    public String getType() { return type; }
    public double getDistancePerDay() { return distancePerDay; }
    public double getCostPerKm() { return costPerKm; }
    public int getTravelDays() { return travelDays; }
}
