package com.nt.runner;

import java.io.FileOutputStream;
import java.io.FileWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.enitity.JobSeeker;
import com.nt.service.IJobSeekerMgmtService;

@Component
public class LobRetriveTestrunner implements CommandLineRunner
	{

	@Autowired
	private IJobSeekerMgmtService jsService;
	@Override
	public void run(String... args) throws Exception {
		
		try {
			JobSeeker js = jsService.showjobSeekerByid(3);
			//Read Blob and Clob Properties data 
			byte [] photoContent = js.getPhoto();
			char [] resumeContent = js.getResume();
			
			//Convert byte[] array into Blob file using Streams
			
			try(FileOutputStream fos = new FileOutputStream("name.jpg")) {
				fos.write(photoContent);
				fos.flush();
				
			}catch(Exception e)
			{
				e.printStackTrace();
			}
			
			//Convert char[] array into Clob file Using Streams
			try(FileWriter writer = new FileWriter("NameSingh.txt")){
				writer.write(resumeContent);
				writer.flush();
				
			}
			System.out.println("Clob is Retrived");
			System.out.println("Blob file is Retrived");
			System.out.println("Job Seeker info::"+js.getJsid()+""+js.getJsName()+""+js.getAddress()+""+js.getQualification()+""+js.getExpectedSalary());
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	}
