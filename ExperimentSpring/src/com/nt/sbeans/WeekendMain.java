
package com.nt.sbeans;
import java.time.LocalDate;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nt.main.WeekendFinder;

public class WeekendMain {
    public static void main(String[] args) {
       
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/nt/cfgs/applicationContext.xml");

        // Get Bean from container
        WeekendFinder checker = (WeekendFinder) context.getBean("dateChecker");

       
        LocalDate today = LocalDate.now(); 
        String result = checker.checkDayType(today);
        System.out.println(result);
    }
}
