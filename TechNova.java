package com.codegnan.OOPsBasic;

import java.util.Scanner;

public class TechNova {
	int id;
	String name;
	int salary;
	int experience;
	double bonus;
	
	public TechNova() {
		this(0,"unknown");
	}
	
	public TechNova(int id,String name) {
		this(id,name,0);
	}
	public TechNova(int id,String name,int salary) {
		this(id,name,salary,0);
		
	}
	public TechNova(int id,String name, int salary,int experience) {
		this(id,name,salary,experience,0);
		
	}
	public TechNova(int id,String name,int salary,int experience,double bonus) {
		
		if(experience<3) {
			bonus=salary*0.05;
		}else if(experience<7) {
			bonus=salary*0.1;
		}else {
			bonus=salary*0.15;
		}
		this.id=id;
		this.name=name;
		this.salary=salary;
		this.experience=experience;
		this.bonus=bonus;
		
		
	}
	
	public void display() {
		System.out.println("Id :"+id);
		System.out.println("name :"+name);
		System.out.println("salary :"+salary);
		System.out.println("experience :"+experience);
		System.out.println("bonus :"+bonus);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enetr size");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
		TechNova i1 =new TechNova(sc.nextInt(),sc.next(),sc.nextInt(),sc.nextInt());
		i1.display();
		}
	}
}
