package com.example.transportcostcomparator;

public class Recommendation {

    public static String getCategory(double monthlyCost) {
        if (monthlyCost < 1000) return "Low Cost";
        if (monthlyCost < 2000) return "Moderate";
        if (monthlyCost < 3000) return "High";
        if (monthlyCost < 5000) return "Very High";
        return "Excessive";
    }

    public static String getRecommendation(double monthlyCost) {
        if (monthlyCost < 1000)
            return "Your transport cost is low. Continue monitoring your monthly spending.";
        if (monthlyCost < 2000)
            return "Your transport cost is moderate. Compare other transport options when possible.";
        if (monthlyCost < 3000)
            return "Your transport cost is high. Consider a more affordable transport option.";
        if (monthlyCost < 5000)
            return "Your transport cost is very high. Review your travel distance and transport choice.";
        return "Your transport cost is excessive. Consider reducing travel costs or using a cheaper alternative.";
    }
}
