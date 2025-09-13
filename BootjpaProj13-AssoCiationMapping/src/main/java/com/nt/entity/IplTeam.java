package com.nt.entity;


import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Table(name="jpa_Team")
@Entity
@Setter
@Getter
@RequiredArgsConstructor
@AllArgsConstructor
public class IplTeam
{
		@Id
		@SequenceGenerator(name="gen1",sequenceName="TID_SEQ",initialValue=1,allocationSize=1)
		@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
		private Integer tid;
		@Column(length=30)
		@NonNull
		private String teamName;
		@Column(length=30)
		@NonNull
		private String owner;
		@Column(length=30)
		@NonNull
		private String captain;
		
		@OneToMany(targetEntity=IplPlayer.class,cascade=CascadeType.ALL ,fetch= FetchType.EAGER)
		@JoinColumn(name="Team_Id",referencedColumnName="TID")
		private Set<IplPlayer> players;
		
		public IplTeam() {
			System.out.println();
		}
		//alt+shift+s,s(toString)
		@Override
		public String toString() {
			return "IplTeam [tid=" + tid + ", teamName=" + teamName + ", owner=" + owner + ", captain=" + captain + "]";
		
		}
		
		
		
		
}
