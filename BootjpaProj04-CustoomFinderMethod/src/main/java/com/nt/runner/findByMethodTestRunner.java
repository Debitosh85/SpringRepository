package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Actor;
import com.nt.repository.IActorRepository;

@Component
public class findByMethodTestRunner implements CommandLineRunner {
	
	@Autowired
	private IActorRepository actorRepo;

	@Override
	public void run(String... args) throws Exception {
		
		//List<Actor> list = actorRepo.findByCategoryEquals("hero");
		//list.forEach(System.out::println);
		
		//actorRepo.getByCategory("hero").forEach(System.out::println);
		
		//actorRepo.readByCategory("hero").forEach(System.out::println);
		
		//actorRepo.findByFeeBetween(10000.0, 20000.0).forEach(System.out::println);
		
		//actorRepo.findByAnameStartingWith("R").forEach(System.out::println);
		
		//actorRepo.findByAnameEndingWith("b").forEach(System.out::println);
		
		//actorRepo.findByAnameContaining("ab").forEach(System.out::println);
		
		//actorRepo.findByCategoryIn(List.of("hero","Comedian","heroine")).forEach(System.out::println);
		
		/*
		 * actorRepo.findByAnameLikeOrderByAnameAsc("%a").forEach(System.out::println);
		 * 
		 * actorRepo.findByAnameLikeOrderByAnameAsc("a%").forEach(System.out::println);
		 * 
		 * actorRepo.findByAnameLikeOrderByAnameAsc("%t%").forEach(System.out::println);
		 */
		
		actorRepo.findByAnameLikeIgnoreCase("%a").forEach(System.out::println);
		
		actorRepo.findByCategoryInAndFeeBetweenOrderByAnameAsc(List.of("hero","Comedian"), 10000.0, 300000.0).forEach(System.out::println);
		
		actorRepo.findByCategoryIsNullOrAddressIn(List.of("hyd","mumbai")).forEach(System.out::println);
	}

}
