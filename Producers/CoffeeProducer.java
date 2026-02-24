package Producers;

import Baristas.Observer;
import java.util.ArrayList;
import java.util.List;

public class CoffeeProducer implements subject {

	private List <Observer> observers;
	private List <CoffeeBatch> batchs;
	public String companyName;
	public String companyOrigin;
	
	//Constructor
	public CoffeeProducer(String companyName, String companyOrigin) {
		this.companyName = companyName;
		this.companyOrigin = companyOrigin;
		observers = new ArrayList<>();
		batchs = new ArrayList<>();
	}
	
	//So that every business can have multiple batchs at a time
	public void addBatch(CoffeeBatch batch) {
		batchs.add(batch);
		notifyObserver();
	}
	
	public void registerObserver(Observer observer) {
		observers.add(observer);
	}
	
	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}
	
	public void notifyObserver() {
		for (Observer observer : observers)
			observer.update(this);
	}
	
	//toString to send batch information
	public String toString() {
		return (batchs.getLast().toString() + " (Cultivated in " + companyOrigin + " from " + companyName + ")\n");
	}
	
}
