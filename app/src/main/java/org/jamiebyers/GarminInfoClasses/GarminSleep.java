package org.jamiebyers.GarminInfoClasses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GarminSleep {
    public long id;
    public long userProfilePK;
    public String calendarDate;

    public long sleepTimeSeconds;
    public long napTimeSeconds;
    public boolean sleepWindowConfirmed;
    public String sleepWindowConfirmationType;

    public long sleepStartTimestampGMT;
    public long sleepEndTimestampGMT;
    public long sleepStartTimestampLocal;
    public long sleepEndTimestampLocal;

    public long deepSleepSeconds;
    public long lightSleepSeconds;
    public long remSleepSeconds;
    public long awakeSleepSeconds;

    public double averageRespirationValue;
    public double lowestRespirationValue;
    public double highestRespirationValue;

    public int awakeCount;
    public double avgSleepStress;
    public double avgHeartRate;

    public String sleepScoreFeedback;
    public String sleepScoreInsight;
    public String sleepScorePersonalizedInsight;

    public SleepScores sleepScores;
    public SleepNeed sleepNeed;
    public SleepNeed nextSleepNeed;


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SleepScores {
        public ScoreDetail totalDuration;
        public ScoreDetail stress;
        public ScoreDetail awakeCount;
        public ScoreDetail overall;
        public ScoreDetail remPercentage;
        public ScoreDetail restlessness;
        public ScoreDetail lightPercentage;
        public ScoreDetail deepPercentage;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ScoreDetail {
        public Double value;
        public String qualifierKey;
        public Double optimalStart;
        public Double optimalEnd;
        public Double idealStartInSeconds;
        public Double idealEndInSeconds;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SleepNeed {
        public long userProfilePk;
        public String calendarDate;
        public long deviceId;
        public String timestampGmt;

        public int baseline;
        public int actual;

        public String feedback;
        public String trainingFeedback;
        public String sleepHistoryAdjustment;
        public String hrvAdjustment;
        public String napAdjustment;

        public boolean displayedForTheDay;
        public boolean preferredActivityTracker;
    }


}
