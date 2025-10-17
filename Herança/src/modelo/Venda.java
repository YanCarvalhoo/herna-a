package modelo;

import Exececao.CampoVazio;

public class Venda {
	
	private double valor;

	public Venda(double valor) {
		
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) throws CampoVazio {
		if (valor < 0) {
			throw new IllegalArgumentException("O valor não pode ser negativo.");
		} else if (valor == 0) {
			throw new CampoVazio("valor");
		}
		this.valor = valor;
	}

}
