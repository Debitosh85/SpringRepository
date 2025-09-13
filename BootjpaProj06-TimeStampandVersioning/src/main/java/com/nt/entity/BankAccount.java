package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class BankAccount
{	
//DataProperties		
@SequenceGenerator(name="gen1",sequenceName="accno_seq",initialValue=100000000,allocationSize=1)
@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)	
@Id
private Long acno;
@Column(length=30)
@NonNull
private String owner;
@Column(length=30)
@NonNull
private String type="savings";
@Column(length=30)
@NonNull
private Double balance;

//MetaDeta Properties
@Version
private Integer updateCount;
@CreationTimestamp
@Column(updatable=false,insertable=true)
private LocalDateTime createdOn;
@Column(updatable=true,insertable=false)
private LocalDateTime lastUpdatedOn;
@Column(length=10)
private String activeSW="active";
@Column(length=20, updatable=false,insertable=true)
private String createdBy;
@Column(length=30 ,insertable=false, updatable=true)
private String upDatedBy;	
}
