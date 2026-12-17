package com.myjava.task3dec;

import java.util.Scanner;

public class Petrol implements Fuel  {
	private double price = 100.00;
	public Petrol(double price) {
		super();
		this.price = price;
	}
	
	public Petrol() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String fuelName() {

		return "Petrol";
	}

	public void accept(Scanner sc) {
	System.out.println("Enter petrol price : ");
	setPrice(sc.nextDouble());
	}
	
	public void show() {
		System.out.println("Petrol price is : "+getPrice());
	}
	
	public String toString() {
		return ("Petrol price "+getPrice()+" L");
		
	}
	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	

}
