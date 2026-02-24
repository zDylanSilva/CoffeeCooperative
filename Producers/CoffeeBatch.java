package Producers;

public class CoffeeBatch {

	private String varietal;
	private String observations;
	private Double availableBatch;
	private String cultivatedHeight;
	
	public CoffeeBatch() {
		setBatch(cultivatedHeight, availableBatch, observations, varietal);
	}


	// Makes it easier to create a Batch instead of calling every single setter or, otherwise sending all parameters on the object instance
	public void setBatch(String cultivatedHeight,
			Double availableBatch,
			String observations,
			String varietal) {
		this.cultivatedHeight = cultivatedHeight;
		this.availableBatch = availableBatch;
		this.observations = observations;
		this.varietal = varietal;
	}

	public String getCultivatedHeight() {
		return cultivatedHeight;
	}
	
	public Double getAvailableBatch() {
		return availableBatch;
	}

	public String getObservations() {
		return observations;
	}

	public String getVarietal() {
		return varietal;
	}

	public String toString() {
		return (varietal +" coffee cultivated at " + cultivatedHeight + " with a batch of " + availableBatch + "lb\n"
				+ "Crop Observations: " + observations);
		
	}
	
	
}
