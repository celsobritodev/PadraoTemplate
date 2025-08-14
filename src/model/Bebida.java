package model;

public abstract class Bebida {
	
	public void prepararBebida() {
		if (possuiIngredientesParaBebida()) {
			prepararIngredientes();
			fazerBebida();
			
		} else {
			throw new RuntimeException("Não há ingredientes suficientes para preparar a bebida.");
		}
	}
	
	protected abstract boolean possuiIngredientesParaBebida();
	protected abstract void prepararIngredientes();
	protected abstract void fazerBebida();
	

}
