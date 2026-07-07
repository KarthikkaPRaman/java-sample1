package com.qspiders.day40;

import com.qspiders.day40.Semresult;

public class Sample2


{
	public static void main(String[] args) 
	{
		Semresult V1=new Semresult("Karthi","ECE",543268l);
	
		System.out.println("name" + V1.getname());
		
		System.out.println("branch" + V1.getbranch());
		
		System.out.println("rollno" + V1.getrollno());
	    V1.setname("Karthikka");
	    System.out.println("name" + V1.getname());
	    V1.setbranch("CSE");
	    System.out.println("branch" + V1.getbranch());
	    V1.setrollno(567843l);
	    System.out.println("rollno" + V1.getrollno());
	    
		
	}
}
