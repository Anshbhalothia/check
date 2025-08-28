package com.eschool.model;

import org.springframework.stereotype.Component;

@Component
public class Dept {
	
	int dptno;
	String dname;
	public int getDptno() {
		return dptno;
	}
	public void setDptno(int dptno) {
		this.dptno = dptno;
	}
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	public Dept(int dptno, String dname) {
		
		this.dptno = dptno;
		this.dname = dname;
	}
	public Dept() {
		
	}
	public void input(int dptno , String dname) {
		this.dptno=dptno;
		this.dname=dname;
	}
	
}
