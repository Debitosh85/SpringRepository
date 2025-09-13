
package com.nt.main;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class WeekendFinder{
    public String checkDayType(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        
        switch (day) {
            case SATURDAY:
            case SUNDAY:
                return date + " is a Weekend enjoy 🎉!";
            default:
                return date + " is a Weekday😥✅!";
        }
    }
}

		
	
	

