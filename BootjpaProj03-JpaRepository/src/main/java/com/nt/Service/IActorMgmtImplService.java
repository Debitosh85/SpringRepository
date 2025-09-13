package com.nt.Service;


import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nt.entity.Actor;
import com.nt.repository.IActorRepository;

@Service
public class IActorMgmtImplService implements IActorMgmtService {
	
	@Autowired
	private IActorRepository actorRepo;

	

	
	/*
	 * @Override public String registerActor(Actor actor) {
	 * 
	 * System.out.println("actorRepo obj class name:: " + actorRepo.getClass() +
	 * "\r\n" + Arrays.toString(actorRepo.getClass().getInterfaces()) + "\r\n" +
	 * Arrays.toString(actorRepo.getClass().getDeclaredMethods()));
	 * 
	 * Actor SavedActor = actorRepo.save(actor);
	 * 
	 * //get the generated id Value int idVal = SavedActor.getAid();
	 * 
	 * return "Actor is Registered"+idVal; }
	 */
	 

@Override
public String removeActorsByIdInBatch(List<Integer> ids) {
	
	//Load Object by ids
	Iterable<Actor> it = actorRepo.findAllById(ids);
	//get the Count of Loaded objects
	long count = StreamSupport.stream(it.spliterator(), false).count();
	
	if(count!=0) {
		actorRepo.deleteAllByIdInBatch(ids);
		return count+"no of of actors are deleted";
	}
	return "Actors not found for Deletion";
}



@Override
public List<Actor> showActorsbyData(Actor actor,boolean ascOrder,String...props) {
	
	Sort sort = Sort.by(ascOrder?Sort.Direction.ASC:Sort.Direction.DESC,props);
	
	Example example = Example.of(actor);
	
	//use Repo
	List<Actor> list = actorRepo.findAll(example,sort);
	
	return list;
}



@Override
public Actor showActorByid(int id) {
	
	return actorRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
	
}



@Override
public Actor fetchId(int id) {
	Actor actor =actorRepo.getReferenceById(id);
	return actor;
}

	
	
	
	
}
