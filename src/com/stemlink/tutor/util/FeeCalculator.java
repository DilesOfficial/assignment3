package com.stemlink.tutor.util;

import com.stemlink.tutor.constants.PlatformConstants;

public class FeeCalculator {
    // Using constants from PlatformConstants
    
    private FeeCalculator() {}

    public static double calculateBaseFee(String bookingType, int hours) {
        double rate;
        switch (bookingType.toUpperCase()) {
            case "URGENT":
                rate = PlatformConstants.STANDARD_HOURLY_RATE * PlatformConstants.URGENT_MULTIPLIER;
                break;
            case "GROUP":
                // Assuming GROUP_DISCOUNT is a multiplier (0.8) for the rate per person? 
                // Or just a discounted rate?
                // PlatformConstants says GROUP_DISCOUNT = 0.8.
                // Previous GROUP_RATE was 1200 (which is 1500 * 0.8).
                rate = PlatformConstants.STANDARD_HOURLY_RATE * PlatformConstants.GROUP_DISCOUNT;
                break;
            case "STANDARD":
            default:
                rate = PlatformConstants.STANDARD_HOURLY_RATE;
                break;
        }
        return rate * hours;
    }

    public static double calculatePlatformFee(double baseFee) {
        return baseFee * PlatformConstants.PLATFORM_FEE_PERCENTAGE;
    }

    public static double calculateTotal(String bookingType, int hours) {
        double baseFee = calculateBaseFee(bookingType, hours);
        double platformFee = calculatePlatformFee(baseFee);
        return baseFee + platformFee;
    }
}
