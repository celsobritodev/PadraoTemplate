package principal;

import model.Bebida;
import model.Cerveja;

public class Main {

	public static void main(String[] args) {
		Bebida bebida = new Cerveja();
		try {
			bebida.prepararBebida();
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
