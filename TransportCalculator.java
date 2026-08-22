package com.example.transportcostcomparator;

public class TransportCalculator {

    public static double dailyCost(double distance, double costPerKm) {
        return distance * costPerKm;
    }

    public static double monthlyCost(double dailyCost, int travelDays) {
        return dailyCost * travelDays;
    }

    public static double monthlyDistance(double distance, int travelDays) {
        return distance * travelDays;
    }
}
