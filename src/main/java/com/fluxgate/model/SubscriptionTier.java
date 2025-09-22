package com.fluxgate.model;

/**
 * Subscription tiers for the API gateway
 * This enum defines the different pricing plans
 */
public enum SubscriptionTier {
    FREE(100, 0.0, "100 API requests per hour"),
    PRO(1000, 29.99, "1,000 API requests per hour + analytics dashboard"),
    ENTERPRISE(Integer.MAX_VALUE, 99.99, "Unlimited API requests + premium support + custom integrations");

    private final int requestLimit;      // Requests per hour
    private final double monthlyPrice;   // USD per month
    private final String description;    // Plan description

    SubscriptionTier(int requestLimit, double monthlyPrice, String description) {
        this.requestLimit = requestLimit;
        this.monthlyPrice = monthlyPrice;
        this.description = description;
    }

    //Getters
    public int getRequestLimit() {
        return requestLimit;
    }

    public double getMonthlyPrice() {
        return monthlyPrice;
    }

    public String getDescription() {
        return description;
    }

    //Business logic methods
    public boolean isFree() {
        return this == FREE;
    }

    public boolean isPaid() {
        return this != FREE;
    }

    public boolean isUnlimited() {
        return this == ENTERPRISE;
    }

    //Calculate overage cost (for requests beyond limit)
    public double getOverageRate() {
        return switch (this) {
            case FREE -> 0.02;           // $0.02 per extra request
            case PRO -> 0.01;           // $0.01 per extra request
            case ENTERPRISE -> 0.0;     // No overage charges for unlimited
        };
    }

    // Format limit fro display
    public String getFormattedLimit() {
        return switch (this) {
            case FREE -> "100 requests/hour";
            case PRO -> "1,000 requests/hour";
            case ENTERPRISE -> "Unlimited requests";
        };
    }
}
