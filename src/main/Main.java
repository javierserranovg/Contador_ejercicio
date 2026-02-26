package main;

import model.CounterModel;
import modelview.CounterModelView;
import view.CounterView;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CounterModel model = new CounterModel(0);
		CounterView view = new CounterView();
		CounterModelView modelview = new CounterModelView(view, model);
	}

}
