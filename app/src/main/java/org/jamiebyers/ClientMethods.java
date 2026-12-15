package org.jamiebyers;

import java.time.LocalDate;

public interface ClientMethods {

    default public String getTodaysData() {
        return LocalDate.now().toString();
    }
}
