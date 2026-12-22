package org.jamiebyers.GarminInfoClasses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GarminInfo {
    public GarminDailySummary summary;
    public List<GarminDailySummary> dailySummaries;

    public GarminSleep todaySleep;
    public List<GarminSleep> sleepSummaries;

    public GarminHeartRate heartRate;
    public GarminHeartRateZones heartRateZones;
    public GarminHRV hrv;
}

