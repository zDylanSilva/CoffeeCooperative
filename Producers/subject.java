package Producers;

import Baristas.Observer;

public interface subject {

	public void registerObserver(Observer observer);
	public void removeObserver(Observer observer);
	public void notifyObserver();
	
}
