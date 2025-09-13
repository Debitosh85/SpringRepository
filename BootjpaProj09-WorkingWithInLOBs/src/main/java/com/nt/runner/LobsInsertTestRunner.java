package com.nt.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.BootjpaProj07WorkingWithInLoBsApplication;
import com.nt.enitity.JobSeeker;
import com.nt.service.IJobSeekerMgmtService;

//@Component
public class LobsInsertTestRunner implements CommandLineRunner
{

    private final BootjpaProj07WorkingWithInLoBsApplication bootjpaProj07WorkingWithInLoBsApplication;
	@Autowired	
	private IJobSeekerMgmtService service;

    LobsInsertTestRunner(BootjpaProj07WorkingWithInLoBsApplication bootjpaProj07WorkingWithInLoBsApplication) {
        this.bootjpaProj07WorkingWithInLoBsApplication = bootjpaProj07WorkingWithInLoBsApplication;
    }
	@Override
	public void run(String... args) throws Exception {
		
		
		try(Scanner sc = new Scanner(System.in)) {
			
			System.out.println("enter jsName");
			String name = sc.next();
			
			System.out.println("Enter address");
			String addrs = sc.next();
			
			System.out.println("Enter Qualification");
			String qlfy = sc.next();
			
			System.out.println("Enter expected Salary");
			Double sal = sc.nextDouble();
			
			System.out.println("Enter Photo File Path:");
			String photoPath = sc.next().trim();
			
			System.out.println("Enter Resume Path");
			String resumePath = sc.next().trim();
			
			//Converting PhotoFileContent to Byte array
			
			byte[] photoContent = null;
			try(FileInputStream fis = new FileInputStream(photoPath);){
				
				photoContent = fis.readAllBytes();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
			//ConVerting resumeFileContent to Char Array
			File file = new File(resumePath);
			int length = (int)file.length();
			char[] resumeContent = new char[length];
			try(FileReader reader = new FileReader(resumePath)){
				reader.read(resumeContent);
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			//Preapare Entity class Object
			
			JobSeeker js = new JobSeeker ();
			js.setJsName(name);
			js.setAddress(addrs);
			js.setQualification(qlfy);
			js.setExpectedSalary(sal);
			js.setPhoto(photoContent);
			js.setResume(resumeContent);
			
			//use the Service 
			String msg = service.registerJobSeeker(js);
			System.out.println(msg);
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}
	}//main

	}//class
