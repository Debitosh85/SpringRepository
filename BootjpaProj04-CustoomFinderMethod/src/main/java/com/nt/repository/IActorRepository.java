package com.nt.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Actor;

public interface IActorRepository extends JpaRepository<Actor,Integer> {
	
	public List<Actor> findByCategoryEquals(String Category);
	public List<Actor> getByCategory(String Category);
	public Iterable<Actor> readByCategory(String Category);
	public Iterable<Actor> findByFeeBetween(double start,double end);
	public Iterable<Actor> findByAnameStartingWith(String initChars);
	public Iterable<Actor> findByAnameEndingWith(String lastChars);
	public Iterable<Actor> findByAnameContaining(String chars);
	public Iterable<Actor> findByCategoryIn(List<String> Category);
	public Iterable<Actor> findByAnameLikeOrderByAnameAsc(String chars);
	public Iterable<Actor> findByAnameLikeIgnoreCase(String name);
	public Iterable<Actor> findByCategoryInAndFeeBetweenOrderByAnameAsc(List<String> categories,double start,double end);
	 
	public Iterable<Actor> findByCategoryIsNullOrAddressIn(List<String> list);
	
}
