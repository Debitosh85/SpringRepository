package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.service.ICollegeManagementService;

@Component
public class ManyToManyTestRunner implements CommandLineRunner
{
		
@Autowired
private ICollegeManagementService service;

	@Override
	public void run(String... args) throws Exception {
		
		
		/*try {
			
			Faculty fac1 = new Faculty("raja","hyd","java");
			Faculty fac2 = new Faculty("Piku","Delhi","Spring");
			
			Student stud1 = new Student("Chinu","Hyd","BE");
			Student stud2 = new Student("Chiku","Mumbai","MCA");
			Student stud3 = new Student("Steve","America","MTech");
			
			//add Students to Faculty
			fac1.getStudent().add(stud1);
			fac1.getStudent().add(stud2);
			fac2.getStudent().add(stud1);
			fac2.getStudent().add(stud2);
			fac2.getStudent().add(stud3);
			
			//add Faculty to Student
			stud1.getFaculty().add(fac1);
			stud2.getFaculty().add(fac2);
			
			//invoke the bmethod
			
			String msg = service.registerFacultiesAndStudents(Arrays.asList(fac1,fac2));
			System.out.println(msg);
		
		}
		catch(Exception e) {
			e.printStackTrace();
		}*/
		
		
		/*try {
			
			Faculty fac1 = new Faculty("Badal","Odisha","java");
			Faculty fac2 = new Faculty("Litu","Baleswar","Spring");
			
			Student stud1 = new Student("Debitosh","Hyd","BCA");
			Student stud2 = new Student("Nexon","Hariyana","B.tech");
			
			
			//add Students to Faculty
			fac1.getStudent().add(stud1);
			fac1.getStudent().add(stud2);
			fac2.getStudent().add(stud1);
			
			
			//add Faculty to Student
			stud1.getFaculty().add(fac1);
			stud2.getFaculty().add(fac2);
			stud1.getFaculty().add(fac2);
			
			//invoke the bmethod
			
			String msg = service.registerStudentsAndFaculties(Arrays.asList(stud1,stud2));
			System.out.println(msg);
		
		}
		catch(Exception e) {
			
		}*/
		
		/*try {
			service.showfacultiesAndtheirStudent().forEach(fac->{
			System.out.println("Faculty::"+fac);
			Set<Student> childs = fac.getStudent();
			childs.forEach(st->{
				System.out.println("Student:"+st);
			});
			
			System.out.println("------------------------------");
			
			});
		}catch(Exception e) {
			e.printStackTrace();
		}
		*/
		
		try {
			String msg = service.removeStudentFromAFaculty(List.of(1003, 1004),53);
			System.out.println(msg);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
