package Exececao;

public class CampoVazio extends Exception {

	private static final long serialVersionUID = 1L;

	public CampoVazio(String nome) {
		super("O campo " + nome + " deve ser preenchido.");
	}
	
	public CampoVazio(double valor) {
		super("O campo " + valor + " deve ser preenchido.");
	}

}
