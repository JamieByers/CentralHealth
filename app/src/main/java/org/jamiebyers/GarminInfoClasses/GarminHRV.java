package org.jamiebyers.GarminInfoClasses;

import java.util.List;

public class GarminHRV {

    public long userProfilePk;

    public HRVSummary hrvSummary;
    public List<HRVReading> hrvReadings;

    public String startTimestampGMT;
    public String endTimestampGMT;
    public String startTimestampLocal;
    public String endTimestampLocal;

    public String sleepStartTimestampGMT;
    public String sleepEndTimestampGMT;
    public String sleepStartTimestampLocal;
    public String sleepEndTimestampLocal;


    // HRV Summary
    public static class HRVSummary {
        public String calendarDate;

        public int weeklyAvg;
        public int lastNightAvg;
        public int lastNight5MinHigh;

        public HRVBaseline baseline;

        public String status;
        public String feedbackPhrase;
        public String createTimeStamp;
    }


    // HRV Baseline
    public static class HRVBaseline {
        public int lowUpper;
        public int balancedLow;
        public int balancedUpper;

        public double markerValue;
    }


    // HRV Readings
    public static class HRVReading {
        public int hrvValue;

        public String readingTimeGMT;
        public String readingTimeLocal;
    }
}
