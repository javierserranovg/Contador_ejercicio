package model;

import java.util.ArrayList;

public class CounterModel {
	private int value;
	private ArrayList<ICounterModelListener> listeners;
	
	public CounterModel(int initialValue) {
		this.value = initialValue;
		this.listeners = new ArrayList<>();
	}
	
	public void add(int number) {
		this.value += number;
		notifyListeners();
	}
	
	public void substract(int number) {
		this.value -= number;
		notifyListeners();
	}
	
	public int getValue() {
		return this.value;
	}
	
	public void addListener(ICounterModelListener listener) {
		this.listeners.add(listener);
	}
	
	public void removeListener(ICounterModelListener listener) {
		this.listeners.remove(listener);
	}
	
	private void notifyListeners() {
		for (ICounterModelListener listener : listeners) {
			listener.onCounterValueChanged(this.value);
		}
	}
}
