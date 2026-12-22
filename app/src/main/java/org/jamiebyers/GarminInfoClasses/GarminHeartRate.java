package org.jamiebyers.GarminInfoClasses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GarminHeartRate {
    public long userProfilePK;
    public String calendarDate;

    public String startTimestampGMT;
    public String endTimestampGMT;
    public String startTimestampLocal;
    public String endTimestampLocal;

    public int maxHeartRate;
    public int minHeartRate;
    public int restingHeartRate;
    public int lastSevenDaysAvgRestingHeartRate;

    public List<List<Double>> heartRateValues;
}
