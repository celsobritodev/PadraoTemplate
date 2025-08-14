package model;

import java.util.Random;

public class Cerveja extends Bebida {

	@Override
	protected boolean possuiIngredientesParaBebida() {
		System.out.println("Indo no banco de dados e validando se possui ingredientes para fazer cerveja");
		return new Random().nextBoolean();
	}

	@Override
	protected void prepararIngredientes() {
		System.out.println("Preparando ingredientes para fazer cerveja");
		
	}

	@Override
	protected void fazerBebida() {
		System.out.println("Fazendo cerveja");	
		
	}
	
	
}
