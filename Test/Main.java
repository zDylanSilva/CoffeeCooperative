package Test;

import Baristas.Barista;
import Producers.CoffeeBatch;
import Producers.CoffeeProducer;

public class Main {

	public static void main(String[] args) {
		
		/*Important note
		 *CoffeeBatch does carry most of the information
		 *however its origin and the producer are CoffeeProducer attributes
		 *they belong there so its easier to read all the parameters going 
		 *in and out of all the objects.
		*/
		
		//Producers instances 
		CoffeeProducer producer1 = new CoffeeProducer("Café Huila", "Huila");
		CoffeeProducer producer2 = new CoffeeProducer("Colombian Coffee Organic", "Santa Rosa");

		//Barista instances
		Barista barista1 = new Barista("Saul", "1");
		Barista barista2 = new Barista("Estrella", "2");
		
		//Barista subscriptions
		producer1.registerObserver(barista2);
		producer1.registerObserver(barista1);
		producer2.registerObserver(barista1);
		
		//Batch instances
		CoffeeBatch batch = new CoffeeBatch();
		CoffeeBatch cocoaBatch1 = new CoffeeBatch();
		CoffeeBatch cocoaBatch2 = new CoffeeBatch();
		
		//Batch setters
		batch.setBatch("610m amsl", 10.0, "Cinnamon additive", "Typica");
		cocoaBatch1.setBatch("1700m amsl", 5.2, "Simple", "Bourbon");
		cocoaBatch2.setBatch("1200m amsl", 5.2, "Vanilla extract additive", "Caturra");
		
		producer1.addBatch(batch);
		producer2.addBatch(cocoaBatch1);
		
		//Removing barista subscription
		producer1.removeObserver(barista2);
		
		//Testing if it actually got removed (if no output is send then its done)
		producer1.addBatch(cocoaBatch2);
	}
	

}
