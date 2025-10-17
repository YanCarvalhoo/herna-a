package modelo;

import java.util.ArrayList;
import java.util.List;

import Exececao.CampoVazio;

public class Vendedor extends Funcionario {
	
	private double percentualComissao;
	List<Venda> vendas = new ArrayList<>();

	public Vendedor(String nome, double salarioBase, double percentualComissao) throws CampoVazio {
		super(nome, salarioBase);
	}

	public double getPercentualComissao() {
		return percentualComissao;
	}

	public void setPercentualComissao(double percentualComissao) {
		this.percentualComissao = percentualComissao;
	}

	public List<Venda> getVendas() {
		return vendas;
	}

	public void setVendas(List<Venda> vendas) {
		this.vendas = vendas;
	}

	@Override
	public double calcularSalario() {
		// TODO Auto-generated method stub
		return 0;
	}

}
