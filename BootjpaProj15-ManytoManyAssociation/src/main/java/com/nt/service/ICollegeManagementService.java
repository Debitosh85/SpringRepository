package com.nt.service;

import com.nt.entity.Faculty;
import com.nt.entity.Student;

public interface ICollegeManagementService
{
   public String registerFacultiesAndStudents(Iterable<Faculty>list);
   
   public String registerStudentsAndFaculties(Iterable<Student>list);
   
   public Iterable<Faculty> showfacultiesAndtheirStudent();
   
   public String removeStudentFromAFaculty(Iterable<Integer>sids,int fid);

}
