package com.myjava.task3dec;

import java.util.Scanner;

public abstract class Vehicle {
	int id;
	String brand;
	public Vehicle() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Vehicle(int id, String brand) {
		super();
		this.id = id;
		this.brand = brand;
	}
	
	public abstract void acceptVehicleDetails(Scanner sc);
	public abstract void showCarDetails();
//		System.out.println("Enter vehicle id :");
//		setId(sc.nextInt());
//		System.out.println("Enter vehicle brand : ");
//		setBrand(sc.nextLine());
		
	public int getId() {
		return id;
	}
	public String getBrand() {
		return brand;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	
}
