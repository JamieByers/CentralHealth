package org.jamiebyers.GymGroupInfoClasses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckInHistory {
    public List<CheckIn> checkIns;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CheckIn {
        public String gymLocationName;
        public String gymLocationAddress;
        public String checkInDate;
        public String timezone;
        public String checkinId;
        public Long expiresIn;
        public long duration;
    }
}
