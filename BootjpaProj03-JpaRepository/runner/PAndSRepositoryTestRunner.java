package com.nt.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;

import com.nt.entity.Actor;
import com.nt.service.IActormgmtService;

public class PAndSRepositoryTestRunner implements CommandLineRunner {

	private IActormgmtService actorService;

	@Override
	public void run(String... args) throws Exception {

		/*
		 * try { //false Iterable<Actor> it = actorService.showAllBySorting(true,
		 * "aname","fee"); it.forEach(System.out::println); } catch(Exception e) {
		 * e.printStackTrace(); }
		 */

		/*
		 * try { Page<Actor> page = actorService.showActorsByPageNo(0, 4);
		 * page.forEach(System.out::println);
		 * System.out.println("Page no::"+(page.getNumber()+1)+"/"+page.getTotalPages())
		 * ; System.out.println("Is the Current Page First page ::"+page.isFirst());
		 * System.out.println("Is the Current Page Last Page ::"+page.isLast());
		 * System.out.println("Is the Current  page has to got Next Page::"+page.hasNext
		 * ()); System.out.println("Is the Current page has got the Previous Page"+page.
		 * hasPrevious());
		 * System.out.println("no. of Elements(records) has got the Page::"+page.
		 * getNumberOfElements()); }catch(Exception e){ e.printStackTrace(); }
		 */
		
		
		/*try {
			Page<Actor> page = actorService.showActorsByPageNoAndSorted(1, 4,true,"aname");
			page.forEach(System.out::println);
		}catch(Exception e) {
			e.printStackTrace();
		}*/
		
		try{
			actorService.showActorsByPagination(3);
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
