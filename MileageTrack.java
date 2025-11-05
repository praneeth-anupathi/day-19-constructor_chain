package com.codegnan.OOPsBasic;

import java.util.Scanner;

public class MileageTrack {
	String vehicleno;
	String brand;
	double liters;
	double distance;
	double mileage;
	
	public MileageTrack() {
		this(null,"unknown");
	}
	public MileageTrack(String vehicleno,String brand) {
		this(vehicleno,brand,0);
	}
	public MileageTrack(String  vehicleno,String brand,double liters) {
		this(vehicleno,brand,liters,0);
	}
	public MileageTrack(String  vehicleno,String brand,double liters,double distance) {
		this(vehicleno,brand,liters,distance,0);
	}
	public MileageTrack(String  vehicleno,String brand,double liters,double distance,double mileage) {
		mileage=distance/liters;
		
		this.vehicleno=vehicleno;
		this.brand=brand;
		this.liters=liters;
		this.distance=distance;
		this.mileage=mileage;
	}
	void display() {
		System.out.println("vehiclenum: "+vehicleno);
		System.out.println("brand: "+brand);
		System.out.println("liters: "+liters);
		System.out.println("distance: "+distance);
		System.out.println("mileage: "+mileage+" km/l");
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		MileageTrack v1=new MileageTrack(sc.next(),sc.next(),sc.nextDouble(),sc.nextDouble());
		v1.display();
	}
	
	
}
