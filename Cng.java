package com.myjava.task3dec;

import java.util.Scanner;

public class Cng implements Fuel {
	private double price;
	
	public Cng() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cng(double price) {
		super();
		this.price = price;
	}

	public void accept(Scanner sc) {
		System.out.println("Enter CNG price : ");
		setPrice(sc.nextDouble());
	}
	
	public void show() {
		System.out.println("CNG price is : "+getPrice());
	}
	@Override
	public String fuelName() {
		return "CNG";
	}

	public String toString() {
		return "CNG price is "+getPrice()+"/L";
		
	}
	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}
