package org.jamiebyers.GarminInfoClasses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true)
public class GarminDailySummary {
    public long userProfileId;
    public String calendarDate;

    // Calories
    public double totalKilocalories;
    public double activeKilocalories;
    public double bmrKilocalories;
    public Double consumedKilocalories;
    public Double remainingKilocalories;

    // Activity
    public int totalSteps;
    public int dailyStepGoal;
    public double totalDistanceMeters;
    public double wellnessDistanceMeters;

    public int highlyActiveSeconds;
    public int activeSeconds;
    public int sedentarySeconds;
    public int sleepingSeconds;

    public int moderateIntensityMinutes;
    public int vigorousIntensityMinutes;
    public int intensityMinutesGoal;

    // Floors
    public double floorsAscended;
    public double floorsDescended;
    public double userFloorsAscendedGoal;

    // Heart rate
    public int minHeartRate;
    public int maxHeartRate;
    public int restingHeartRate;
    public int lastSevenDaysAvgRestingHeartRate;

    // Stress
    public double averageStressLevel;
    public int maxStressLevel;
    public double stressPercentage;
    public double restStressPercentage;
    public double activityStressPercentage;
    public double lowStressPercentage;
    public double mediumStressPercentage;
    public double highStressPercentage;

    // Body Battery
    public int bodyBatteryChargedValue;
    public int bodyBatteryDrainedValue;
    public int bodyBatteryHighestValue;
    public int bodyBatteryLowestValue;
    public int bodyBatteryMostRecentValue;
    public int bodyBatteryDuringSleep;
    public int bodyBatteryAtWakeTime;

    // Respiration
    public double avgWakingRespirationValue;
    public double highestRespirationValue;
    public double lowestRespirationValue;
    public double latestRespirationValue;

    // Nested objects
    public BodyBatteryDynamicFeedbackEvent bodyBatteryDynamicFeedbackEvent;
    public BodyBatteryDynamicFeedbackEvent endOfDayBodyBatteryDynamicFeedbackEvent;
    public List<BodyBatteryActivityEvent> bodyBatteryActivityEventList;


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class BodyBatteryDynamicFeedbackEvent {
        public String eventTimestampGmt;
        public String bodyBatteryLevel;
        public String feedbackShortType;
        public String feedbackLongType;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class BodyBatteryActivityEvent {
        public String eventType;
        public String eventStartTimeGmt;
        public int timezoneOffset;
        public long durationInMilliseconds;
        public int bodyBatteryImpact;

        public String feedbackType;
        public String shortFeedback;

        public long deviceId;
        public String activityName;
        public String activityType;
        public String activityId;
        public String eventUpdateTimeGmt;
    }

}
