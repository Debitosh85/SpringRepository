package com.nt.sbeans;


	import java.time.LocalDate;

	import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

	@Component("Sf")
	public class SeasonFinder {

		@Autowired
		private LocalDate date;
		
		public String findseason() {
			int month = date.getMonthValue();
			
			if(month>=3 && month <=6) {
				return "Summer Season";
			}
			else if(month>=7 && month <= 10){
				return "rainy Season";
			}
			else {
				return "winter Season";
			}
		}
		
		
	}

