package com.nt.sbeans;

public class IntrestCalculator {

	
	private double pAmt;
	private double rI;
	private int time;
	public void setpAmt(double pAmt) {
		this.pAmt = pAmt;
	}
	public void setrI(double rI) {
		this.rI = rI;
	}
	public void setTime(int time) {
		this.time = time;
	}
	
	public double intrestCalc() {
		return pAmt * rI * time / 100;
		
	}
}
