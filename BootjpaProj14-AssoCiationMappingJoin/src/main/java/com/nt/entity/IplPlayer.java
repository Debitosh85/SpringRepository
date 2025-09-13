package com.nt.entity;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="jpa_Player")
@Setter
@Getter
@RequiredArgsConstructor
@AllArgsConstructor
public class IplPlayer
{
  @Id
  @SequenceGenerator(name="player1",sequenceName="PID_SEQ",initialValue=100,allocationSize=1)
  @GeneratedValue(generator="player1",strategy=GenerationType.SEQUENCE)
  private Integer pId;
  @Column(length=30)
  @NonNull
  private String pName;
  @Column(length=30)
  @NonNull
  private String pAddress;
  @NonNull
  private Double pPrice;
  
  @ManyToOne(targetEntity=IplTeam.class,cascade=CascadeType.ALL,fetch=FetchType.EAGER)
  @JoinColumn(name="Team_Id")
  private IplTeam team;

  public IplPlayer() {
	  System.out.println("0 param Constrctor");
  }
  
  
  @Override
  public String toString() {
	return "IplPlayer [pId=" + pId + ", pName=" + pName + ", pAddress=" + pAddress + ", pPrice=" + pPrice + "]";
  }
  
 
  

}
