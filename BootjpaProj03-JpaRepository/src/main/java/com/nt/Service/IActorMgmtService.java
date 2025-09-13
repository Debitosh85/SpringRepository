package com.nt.Service;

import java.util.List;

import com.nt.entity.Actor;



public interface IActorMgmtService {
	
	//public String registerActor(Actor actor);
	
	public String removeActorsByIdInBatch(List<Integer>ids);
	
	public List<Actor> showActorsbyData(Actor Actor,boolean ascOrder,String...props);
	
	public Actor showActorByid(int id);
	
	public Actor fetchId(int id);

}
