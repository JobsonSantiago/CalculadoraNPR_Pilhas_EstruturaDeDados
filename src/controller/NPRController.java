package controller;

import javax.swing.JOptionPane;

import model.Pilha;

public class NPRController {

	public NPRController() {
		super();
	}

	// Método para verificar se valor digitado é numero ou não
	public boolean isNumber(String valor) {
		try {
			Integer.parseInt(valor);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	// Insere valor na pilha
	public void insereValor(Pilha p, int valor) {
		p.push(valor);
	}

	// Efetua operação
	public int npr(Pilha p, String operacao) {
		// Se tamanho da pilha é menor que 2
		if (p.size() < 2) {
			JOptionPane.showMessageDialog(null, "Valores insuficientes na pilha");
			return 0;
		}
		// De acordo com sinal de operação efetua a conta
		int r = 0;
		try {
			int n1, n2;
			switch (operacao) {
			case "+":
				n1 = p.pop();
				n2 = p.pop();
				r = n1 + n2;
				p.push(r);
				break;
			case "-":
				n1 = p.pop();
				n2 = p.pop();
				r = n2 - n1;
				p.push(r);
				break;
			case "/":
				n1 = p.pop();
				n2 = p.pop();
				r = n2 / n1;
				p.push(r);
				break;
			case "*":
				n1 = p.pop();
				n2 = p.pop();
				r = n1 * n2;
				p.push(r);
				break;
			default:
				JOptionPane.showMessageDialog(null, "Não é sinal de operação");
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return r;
	}

}
