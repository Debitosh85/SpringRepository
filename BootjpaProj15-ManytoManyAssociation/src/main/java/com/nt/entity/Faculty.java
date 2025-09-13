package com.nt.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@NoArgsConstructor
public class Faculty
	{
		
		@Id
		@GeneratedValue(strategy=GenerationType.SEQUENCE)
		private Integer fid;
		@Column(length=30)
		@NonNull
		private String name;
		@Column(length=30)
		@NonNull
		private String address;
		@Column(length=30)
		@NonNull
		private String subject;
	
		@ManyToMany(targetEntity=Student.class,cascade= CascadeType.ALL,fetch=FetchType.EAGER)
		@JoinTable(name="Faculties_Students",joinColumns= @JoinColumn(name="faculty_id",referencedColumnName="fid")
		,inverseJoinColumns=@JoinColumn(name="Student_id",referencedColumnName="stid"))
		private Set<Student> student = new HashSet<Student>();

		@Override
		public String toString() {
			return "Faculty [id=" + fid + ", name=" + name + ", address=" + address + ", subject=" + subject + "]";
		}
		
		
		

	}
