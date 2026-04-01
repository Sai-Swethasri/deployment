package com.klu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_s5")
public class Student 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "studentid")
	Long sid;
	@Column(name = "studentname")
	String sname;
	@Column(name = "studentdepartment")
	String sdep;
	public Long getSid() 
	{
		return sid;
	}
	public void setSid(Long sid) 
	{
		this.sid = sid;
	}
	public String getSname() 
	{
		return sname;
	}
	public void setSname(String sname) 
	{
		this.sname = sname;
	}
	public String getSdep() 
	{
		return sdep;
	}
	public void setSdep(String sdep) 
	{
		this.sdep = sdep;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sdep=" + sdep + "]";
	}
	
}
