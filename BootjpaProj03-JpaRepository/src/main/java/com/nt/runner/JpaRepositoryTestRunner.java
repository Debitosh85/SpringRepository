package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.Service.IActorMgmtService;
import com.nt.entity.Actor;


@Component
public class JpaRepositoryTestRunner implements CommandLineRunner {

	@Autowired
	private IActorMgmtService actorService;

	@Override
	public void run(String... args) throws Exception {

		
		/*
		 * try { Actor actor = new Actor(); actor.setAname("raja");
		 * actor.setAddress("Odisha"); actor.setCategory("hero"); actor.setFee(90000.0);
		 * 
		 * // invoke the method String msg = actorService.registerActor(actor);
		 * System.out.println(msg);
		 * 
		 * } catch(Exception e) { e.printStackTrace(); }
		 * 
		 */
		
		
		/*
		 * try {
		 * 
		 * String msg = actorService.removeActorsByIdInBatch(List.of(201,202,566));
		 * System.out.println(msg);
		 * 
		 * 
		 * }catch(Exception e) {
		 * 
		 * }
		 */
		  
		/*
		 * try {
		 * 
		 * Actor actor = new Actor(); actor.setAname("Rk Kappor");
		 * actor.setCategory("hero"); List<Actor> list =
		 * actorService.showActorsbyData(actor,true,"aname");
		 * list.forEach(System.out::println);
		 * 
		 * 
		 * } catch(Exception e) { e.printStackTrace(); }
		 */
		
		try {
			Actor actor = actorService.showActorByid(1056);
			//System.out.println("Actor info"+actor);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		try {
			Actor actor = actorService.fetchId(105);
			System.out.println("Actor Data:"+actor);
		}
		catch(Exception e) {
			
			e.printStackTrace();
			
		}
		
		 

	}

}
