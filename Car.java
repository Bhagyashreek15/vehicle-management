package com.myjava.task3dec;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.OptionalDouble;
import java.util.Scanner;

public class Car extends Vehicle implements Comparable<Car> {
	private String model;
	private double price;
	private Fuel fuel;
	boolean running = true;
	
	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Car(String model, double price, Fuel fuel) {
		super();
		this.model = model;
		this.price = price;
		this.fuel = fuel;
	}


	public Car(int id, String brand) {
		super(id, brand);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void acceptVehicleDetails(Scanner sc) {
		System.out.println("Enter car id: ");
		setId(sc.nextInt());
		System.out.println("Enter car model : ");
		setModel(sc.next());
		System.out.println("Enter car price : ");
		setPrice(sc.nextDouble());
		System.out.println("Enter car brand : ");
		setBrand(sc.next());
		this.selectFuel(sc);

	}

	@Override
	public void showCarDetails() {
		System.out.println("Car id is :"+getId());
		System.out.println("Car model is :"+getModel());
		System.out.println("Car brand is :"+getBrand());
		System.out.println("Car price is "+getPrice());
	}
	
	@Override
	public int compareTo(Car car) {
		if(this.getPrice()>car.getPrice()) 
		return -1;
		if(this.getPrice()<car.getPrice()) 
		return 1;
		else 
		return 0;
	}

	public static void sortByPrice(ArrayList<Car> list) {
		Collections.sort(list);
		showAllCars(list);
	}

	public static void printCarSortedByPrice() {
		
	}
	
	public static void showAllCars(ArrayList<Car> list) {
		if (list.isEmpty()) {
			System.out.println("No car's found");
			return;
		}

		System.out.println("\n===== Car Records =====");
		System.out.printf("%-5s | %-10s | %-10s | %-12s | %-28s%n",
				"ID", "Brand", "Model", "Price", "Fuel");
		System.out.println("-------------------------------------------------------------------------");
		
		//using stream api
//		list.stream().forEach(c->{
//			String fuelInfo = (c.getFuel() != null) ? c.getFuel().toString().trim() : "N/A";
//			System.out.printf("%-5d | %-10s | %-10s | %-12.2f | %-28s%n",
//					c.getId(), c.getBrand(), c.getModel(), c.getPrice(), fuelInfo);
//		});
			
		//without using stream api
		for (int i = 0; i < list.size(); i++) {
			Car c = list.get(i);
			String fuelInfo = (c.getFuel() != null) ? c.getFuel().toString().trim() : "N/A";
			System.out.printf("%-5d | %-10s | %-10s | %-12.2f | %-28s%n",
					c.getId(), c.getBrand(), c.getModel(), c.getPrice(), fuelInfo);
		}
	}
	
	//total price of cars
	public double totalPriceOfCars(ArrayList<Car> list) {
		if(list.isEmpty() || list == null) {
			return 0.0;
		}
		return list.stream()
				.mapToDouble(car->getPrice())
				.sum();
	}
	
	//average price of cars 
	public double avgPriceOfCars(ArrayList<Car> list) {
		if(list.isEmpty() || list == null) {
			return 0.0;
		}
		return list.stream()
				.mapToDouble(car->getPrice())
				.average()
				.orElse(0.0);	
	}
	
	//count of cars
	public int countOfCars(ArrayList<Car> list) {
		if(list.isEmpty()) {
			return 0;
		}
		
		return (int)list.stream()
				.mapToInt(car->getId())
				.count();
	}
	
	//max price of cars
	public double maxPriceOfCars(ArrayList<Car> list) {
		if(list.isEmpty()) {
			return 0.0;
		}
		
		return list.stream()
				.mapToDouble(car->getPrice())
				.max()
				.orElse(0.0);
	}
	

	//minimum price of cars
	public double minPriceOfCars(ArrayList<Car> list) {
		if(list.isEmpty()) {
			return 0.0;
		}
		
		return list.stream()
				.mapToDouble(car->getPrice())
				.min()
				.orElse(0.0);
	}
	
	//
	public void petrolCars(ArrayList<Car> list) {
		if(list.isEmpty()) {
			System.out.println("no cars found");
			return;
		}
		System.out.println("%-5d | %-10s");
		 list.stream()
				.filter(c-> c.getFuel() instanceof Petrol)
				.forEach(c -> {
					String fuelInfo = c.getFuel().toString().trim();
		            System.out.printf("%-5d | %-10s | %-10s | %-12.2f | %-28s%n",
		                    c.getId(), c.getBrand(), c.getModel(), c.getPrice(), fuelInfo);
		        });
			
	}
	public void addMultipleCars(ArrayList<Car> list) {
	//incomplete bcz of 5 iterations	
//		list.stream().forEach(c->{
//			Scanner sc = new Scanner(System.in);
//			c.acceptVehicleDetails(sc);
//			list.add(c);
//		});
        for(int i = 0;i<5;i++) {
        	//System.out.println("Car "+i);
        	Car c= new Car();
        	Scanner sc = new Scanner(System.in);
        	c.acceptVehicleDetails(sc);
        	list.add(c);
        }

    }

    public void selectFuel(Scanner sc) {
		System.out.print("Select Fuel (1.Petrol  2.Diesel  3.CNG): ");
		int fuelChoice = sc.nextInt();

		switch (fuelChoice) {
			case 1:
				Petrol p = new Petrol();
				p.accept(sc);
				this.fuel = p;
				break;
			case 2:
				Disel d = new Disel();
				d.accept(sc);
				this.fuel = d;
				break;
			case 3:
				Cng c = new Cng();
				c.accept(sc);
				this.fuel = c;
				break;
			default:
				System.out.println("Enter valid fuel");
				break;
		}
	}	
    
    public void performAction(ArrayList list) {
        while(running) {
            System.out.println("===Enter choice to perform action===\n 1. Add Car\n 2. Search Car\n 3. Delete Car\n 4. Update Car\n 5. Show Car\n 6. Exit ");
           Scanner sc = new Scanner(System.in);
            switch (sc.nextInt()) {
    		case 1:
                addMultipleCars(list);
    			break;
    		case 2:
    			break;
    		case 3:
    			break;
    		case 4:
    			break;
    		case 5 : 
    			Collections.sort(list);
    			showAllCars(list);
    		case 6:
    			running = false;
    			break;
    		default:
    			System.out.println("Invalid input");
    			break;
    		}

        }
	}

    
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Car id "+getId()+"\nbrand "+getBrand()+"\nmodel "+getModel()+"\nPrice "+getPrice()+ "\nFuel "+getFuel()+"\nFuel price ";
	}
	public String getModel() {
		return model;
	}

	public double getPrice() {
		return price;
	}

	public Fuel getFuel() {
		return fuel;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setFuel(Fuel fuel) {
		this.fuel = fuel;
	}


	
	
}
