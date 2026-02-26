package modelview;

import java.awt.event.ActionListener;

import model.CounterModel;
import model.ICounterModelListener;
import view.CounterView;

public class CounterModelView implements ICounterModelListener, ActionListener {
	private CounterView view;
	private CounterModel model;

	public CounterModelView(CounterView view, CounterModel model) {
		this.view = view;
		this.view.setCounterText(String.valueOf(model.getValue()));
		this.view.setActionListener(this);
		this.model = model;
		this.model.addListener(this);
	}

	@Override
	public void onCounterValueChanged(int newValue) {
		// TODO actualizar la vista con el nuevo valor del contador
	}
	
	@Override
	public void actionPerformed(java.awt.event.ActionEvent e) {
		// Recuperar el comando de acción del evento para determinar qué botón fue presionado
		String command = e.getActionCommand();
		
		// TODO comunicarse con el modelo para actualizar el contador
	}

}
