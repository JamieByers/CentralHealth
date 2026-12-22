package org.jamiebyers.GarminInfoClasses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GarminHeartRateZones {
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
}
