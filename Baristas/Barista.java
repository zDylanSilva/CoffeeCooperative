package Baristas;

import Producers.CoffeeProducer;

public class Barista implements Observer {
	    private String name;
	    private String id;

	    public Barista(String name, String id) {
	        this.name = name;
	        this.id = id;
	    }

	    @Override
	    public void update(CoffeeProducer producer) {
	    	//Notifying the observer
			System.out.println("Hello " + name + ", the new batch is: " + producer.toString());
	    }

}