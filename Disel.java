package com.myjava.task3dec;

import java.util.Scanner;

public class Disel implements Fuel {
	private double price;
	
	public Disel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Disel(double price) {
		super();
		this.price = price;
	}

	public void accept(Scanner sc) {
		System.out.println("Enter diesel price : ");
		setPrice(sc.nextDouble());
	}
	
	public void show() {
		System.out.println("Diesel price is "+getPrice());
	}
	
	@Override
	public String fuelName() {
		return "Diesel";
	}
	public String toString() {
		return "Disel price is "+getPrice()+"/L";
		
	}
	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	

}
