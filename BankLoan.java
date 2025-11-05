package com.codegnan.OOPsBasic;

import java.util.Scanner;

public class BankLoan {
	int loanId;
	String name;
	double amount;
	String loanType;
	double total;
	
	public BankLoan() {
		this(0,"unknown");
	}
	public BankLoan(int loanId,String name) {
		this(loanId,name,0);
	}
	public BankLoan(int loanId,String name,double amount) {
		this(loanId,name,amount,"unknown");
	}
	public BankLoan(int loanId,String name,double amount,String loanType) {
		this(loanId,name,amount,loanType,0);
	}
	public BankLoan(int loanId,String name,double amount,String loanType,double total) {
		if(loanType.equalsIgnoreCase("home")) {
			total=amount*1.08;
		}else if(loanType.equalsIgnoreCase("car")) {
			total=amount*1.09;
		}else if(loanType.equalsIgnoreCase("personal loan")) {
			total=amount*1.1;
		}
		
		this.loanId=loanId;
		this.name=name;
		this.amount=amount;
		this.loanType=loanType;
		this.total=total;
	}
	
	void display() {
		System.out.println("loan id: "+loanId);
		System.out.println("name:"+name);
		System.out.println("amount: "+amount);
		System.out.println("loan type: "+loanType);
		System.out.println("total: "+total);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter num of persons");
		int n=sc.nextInt();
		for(int p=1;p<=n;p++) {
		BankLoan p1=new BankLoan(sc.nextInt(),sc.next(),sc.nextDouble(),sc.next());
		p1.display();
		}
	}
}