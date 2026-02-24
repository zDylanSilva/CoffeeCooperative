package Baristas;

import Producers.CoffeeProducer;

public interface Observer {

	//update gets a CoffeeProducer object since it has the whole toString method
	public void update(CoffeeProducer producer);
}
