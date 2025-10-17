package modelo;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import Exececao.CampoVazio;

public class Programador extends Funcionario {

	List<String> linguagens = new ArrayList<>();

	public Programador(String nome, double salarioBase) throws CampoVazio {
		super(nome, salarioBase);
	}

	public void incluirLinguagem() {
		String inc =JOptionPane.showInputDialog(null, "Digite a linguagem:");
		
		if (inc == null) {
			 JOptionPane.showMessageDialog(null, "Operação cancelada.");
		        return;
		}
		
		switch(inc) {
		case "C" -> linguagens.add("C");
		case "Java" -> linguagens.add("Java");
		case "C#" -> linguagens.add("C#");
		case "Python" -> linguagens.add("Python");
		default -> JOptionPane.showMessageDialog(null, "Linguagem não reconhecida.");
		}
	}


	public void removerLinguagem() {
	}
	
	@Override
	public double calcularSalario() {
		return 0;
	}

}