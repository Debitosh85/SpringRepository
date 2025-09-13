package com.nt.service;

import java.util.List;
import java.util.Set;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Faculty;
import com.nt.entity.Student;
import com.nt.repository.IFacultyRepoSitory;
import com.nt.repository.IStudentRepoSitory;

import jakarta.transaction.Transactional;

@Service
public class CollegeMgmtServiceImpl implements ICollegeManagementService
{
	@Autowired	
    IFacultyRepoSitory facultyRepo;
	
	@Autowired
	IStudentRepoSitory StudentRepo;

	@Override
	public String registerFacultiesAndStudents(Iterable<Faculty> list) {
		
		
		//Save the Object
		
		Iterable <Faculty> savedList = facultyRepo.saveAll(list);
	    long count = StreamSupport.stream(savedList.spliterator(), true).count();
	
		return count+"no. of faculty and their Students are Saved";
	}

	@Override
	public String registerStudentsAndFaculties(Iterable<Student> list) {
		
		Iterable <Student> savedlist = StudentRepo.saveAll(list);
	     long count = StreamSupport.stream(savedlist.spliterator(), true).count();
		
		
		return count+"no. of Students and their faculties are Saved";
	}

	@Override
	public Iterable<Faculty> showfacultiesAndtheirStudent() {
		
		return facultyRepo.findAll();
	}

	@Override
	@Transactional
	public String removeStudentFromAFaculty(Iterable<Integer> sids, int fid) {
		
		//Load Students
		List<Student> list =StudentRepo.findAllById(sids);
		
		//Load Faculty
		Faculty fac1 = facultyRepo.findById(fid).orElseThrow(()->new IllegalArgumentException("Invalid id"));
		
		//get all the students of a faculty
		Set<Student> childs = fac1.getStudent();
		childs.removeAll(list);
		//update the faculty
		facultyRepo.save(fac1);
		return "removed"+sids+"students from"+fid+"faculty";
	}
	
	
	
	

}
