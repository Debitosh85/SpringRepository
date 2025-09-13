package com.nt.enitity;


import lombok.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@RequiredArgsConstructor
public class JobSeeker {
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private Integer jsid;
		@Column(length=30)
		@NonNull
		private String jsName;
		@NonNull
		@Column(length=30)
		private String address;
		@NonNull
		@Column(length=20)
		private String qualification;
		@NonNull
		private Double expectedSalary;
		@NonNull
		@Lob
		private byte[] photo;
		@NonNull
		@Lob
		private char[] resume;
	}
