package controle;

import java.util.ArrayList;
import java.util.List;

import modelo.Funcionario;

public  class Empresa {
	
	private String nome;
	List<Funcionario> funcionario = new ArrayList<>();
	
	public Empresa(String nome) {
		
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public List<Funcionario> getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(List<Funcionario> funcionario) {
		this.funcionario = funcionario;
	}
	
	public void incluirFuncionario() {
		
	}

	public void removerFuncionario() {}
	
	public void calcularCustosSalario() {}
}
