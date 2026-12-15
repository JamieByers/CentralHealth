
package org.jamiebyers.InfoClasses;

import java.util.Map;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GarminInfo {

    // Daily summary
    public long userProfileId;
    public int totalKilocalories;
    public int activeKilocalories;
    public int bmrKilocalories;
    public Integer consumedKilocalories;
    public Integer remainingKilocalories;
    public int totalSteps;
    public Integer netCalorieGoal;
    public long totalDistanceMeters;
    public long wellnessDistanceMeters;
    public long userDailySummaryId;
    public String uuid;
    public int dailyStepGoal;

    public String wellnessStartTimeGmt;
    public String wellnessStartTimeLocal;
    public String wellnessEndTimeGmt;
    public String wellnessEndTimeLocal;

    public long durationInMilliseconds;
    public String wellnessDescription;

    public int highlyActiveSeconds;
    public int activeSeconds;
    public int sedentarySeconds;
    public int sleepingSeconds;

    public boolean includesWellnessData;
    public boolean includesActivityData;
    public boolean includesCalorieConsumedData;

    public int moderateIntensityMinutes;
    public int vigorousIntensityMinutes;
    public double floorsAscendedInMeters;
    public double floorsDescendedInMeters;
    public double floorsAscended;
    public double floorsDescended;
    public int intensityMinutesGoal;
    public int userFloorsAscendedGoal;


    // Stress
    public int averageStressLevel;
    public int maxStressLevel;

    public int stressDuration;
    public int restStressDuration;
    public int activityStressDuration;
    public int uncategorizedStressDuration;
    public int totalStressDuration;

    public int lowStressDuration;
    public int mediumStressDuration;
    public int highStressDuration;

    public double stressPercentage;
    public double restStressPercentage;
    public double activityStressPercentage;
    public double uncategorizedStressPercentage;
    public double lowStressPercentage;
    public double mediumStressPercentage;
    public double highStressPercentage;

    public String stressQualifier;

    // Body Battery
    public int bodyBatteryChargedValue;
    public int bodyBatteryDrainedValue;
    public int bodyBatteryHighestValue;
    public int bodyBatteryLowestValue;
    public int bodyBatteryMostRecentValue;
    public int bodyBatteryDuringSleep;
    public int bodyBatteryAtWakeTime;
    public int bodyBatteryVersion;


    // Blood oxygen (SpO2)
    public Double averageSpo2;
    public Double lowestSpo2;
    public Double latestSpo2;

    public String latestSpo2ReadingTimeGmt;
    public String latestSpo2ReadingTimeLocal;


    // Environmental
    public int averageMonitoringEnvironmentAltitude;


    // Respiration
    public int avgWakingRespirationValue;
    public int highestRespirationValue;
    public int lowestRespirationValue;
    public int latestRespirationValue;
    public String latestRespirationTimeGMT;
    public int respirationAlgorithmVersion;


    // General
    public String source;
    public String lastSyncTimestampGMT;


    // Body Battery dynamic feedback
    public static class BodyBatteryDynamicFeedbackEvent {
        public String eventTimestampGmt;
        public String bodyBatteryLevel;
        public String feedbackShortType;
        public String feedbackLongType;
    }


    // Body Battery activity events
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
        public Long activityId;
        public String eventUpdateTimeGmt;
    }


    // Nested objects and lists
    public BodyBatteryDynamicFeedbackEvent bodyBatteryDynamicFeedbackEvent;
    public BodyBatteryDynamicFeedbackEvent endOfDayBodyBatteryDynamicFeedbackEvent;
    public List<BodyBatteryActivityEvent> bodyBatteryActivityEventList;


    // Sleep Data

    public long id;
    public String calendarDate;

    public long sleepTimeSeconds;
    public long napTimeSeconds;

    public long sleepStartTimestampGMT;
    public long sleepEndTimestampGMT;

    public long deepSleepSeconds;
    public long lightSleepSeconds;
    public long remSleepSeconds;
    public long awakeSleepSeconds;

    public int awakeCount;
    public int avgSleepStress;
    public int avgHeartRate;

    public String sleepScoreFeedback;
    public String sleepScoreInsight;
    public String sleepScorePersonalizedInsight;

    public Map<String, SleepScore> sleepScores;

    public SleepNeed sleepNeed;
    public SleepNeed nextSleepNeed;

    public int measurableAwakeDuration;
    public int measurableAsleepDuration;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SleepScore {
        public Integer value;
        public String qualifierKey;
        public Integer optimalStart;
        public Integer optimalEnd;
        public Double idealStartInSeconds;
        public Double idealEndInSeconds;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SleepNeed {
        public String calendarDate;
        public int baseline;
        public int actual;
        public String feedback;
        public String trainingFeedback;
        public String sleepHistoryAdjustment;
        public String hrvAdjustment;
        public String napAdjustment;
    }

    // Heart Rate

    public long userProfilePK;

    public String startTimestampGMT;
    public String endTimestampGMT;
    public String startTimestampLocal;
    public String endTimestampLocal;

    public int maxHeartRate;
    public int minHeartRate;
    public int restingHeartRate;
    public int lastSevenDaysAvgRestingHeartRate;

    public int minAvgHeartRate;
    public int maxAvgHeartRate;
    public Integer abnormalHeartRateAlertsCount;

    public List<HeartRateValueDescriptor> heartRateValueDescriptors;
    public List<List<Long>> heartRateValues;

    public static class HeartRateValueDescriptor {
        public int index;
        public String key;
    }

    // Heart Rate Zones

    public String trainingMethod;

    public Integer restingHeartRateUsed;
    public Integer lactateThresholdHeartRateUsed;

    public int zone1Floor;
    public int zone2Floor;
    public int zone3Floor;
    public int zone4Floor;
    public int zone5Floor;

    public int maxHeartRateUsed;

    public boolean restingHrAutoUpdateUsed;

    public String sport;


    // Basic Functions

    public void display() {
        System.out.println("\n========== GARMIN INFO ==========");

        for (var field : this.getClass().getDeclaredFields()) {
            try {
                field.setAccessible(true);

                System.out.printf("%-35s : %s%n",
                    field.getName(),
                    field.get(this));

            } catch (IllegalAccessException e) {
                System.out.println("Could not access " + field.getName());
            }
        }

        System.out.println("=================================\n");
    }

}

