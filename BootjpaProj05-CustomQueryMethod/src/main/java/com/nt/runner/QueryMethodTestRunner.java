package com.nt.runner;



import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.repository.IActorRepository;

@Component
public class QueryMethodTestRunner implements CommandLineRunner {
	
	@Autowired
	private IActorRepository actorRepo;

	@Override
	public void run(String... args) throws Exception {
		
		//actorRepo.showActorsByFee(9000000.0 , 10000000.0).forEach(System.out::println);
		
		/*actorRepo.showActorsByCategories("hero","comedian","Side hero").forEach(System.out::println);
		System.out.println("--------------");
		actorRepo.showActorsDataByCategories("hero", "comedian","Side hero").forEach(row->{
			for(Object cat:row) {
				System.out.println(cat+"");
				
			}
			System.out.println();
		});
		
		System.out.println("_________");
		
		actorRepo.showActorsFeeByCategories("hero", "comedian","Side hero").forEach(System.out::println);
		*/
		
	/*  System.out.println("Deepika actor details:"+actorRepo.fetchActorByName("raja"));
		
		System.out.println("----------------");
		
		Object row[] = (Object[])actorRepo.fetchActorDataByName("raja");
		
		System.out.println("Deepika actor Multiple Details::"+Arrays.toString(row));
		
		System.out.println("--------------------------");
		
		System.out.println("Deepika actor Fee"+actorRepo.fetchActorFeeByName("raja"));
		
	*/
		
	/*  System.out.println("Actors Count::"+actorRepo.getUniqueActorCategoryCount());
		Object row[] = (Object[])actorRepo.showActorAggregateDate();
		System.out.println("Actors count::"+row[0]);
		System.out.println("Actors fee avg::"+row[1]);
		System.out.println("Actors min fee::"+row[2]);
		System.out.println("Actors max fee::"+row[3]);
		System.out.println("Sum of fee::"+row[4]);
	*/
		
	/*
	int count = actorRepo.updateActorsFeeByCategories("hero", "comedian", 10.0);
	System.out.println("No of Actors that are Updated:"+count);
	*/
		
	/*	int count1= actorRepo.deleteActorsByFeeRange(1000, 90000);	
		System.out.println("no of Actors that are delete"+count1);
		*/
		
		try {
			LocalDateTime ldt = actorRepo.showSysDateTime();
			System.out.println(ldt);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		}
	}


