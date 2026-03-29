package view;

import model.*;

import javax.swing.JOptionPane;

import controller.NPRController;

public class Principal {

	public static void main(String[] args) {

		NPRController npr = new NPRController();
		Pilha p = new Pilha();

		int opc = 0;

		while (opc != 2) {
			opc = Integer.parseInt(JOptionPane.showInputDialog("Digite opção: \n1- Inserir \n2- Sair"));
			switch (opc) {
			case 1:
				String valor = JOptionPane.showInputDialog("Digite número ou operação: ");
				if (npr.isNumber(valor)) {
					npr.insereValor(p, Integer.parseInt(valor));
				} else {
					JOptionPane.showMessageDialog(null, "Resultado: " + npr.npr(p, valor));
				}
				break;
			case 2:
				JOptionPane.showMessageDialog(null, "Fim");
				System.exit(0);
				break;
			default:
				JOptionPane.showMessageDialog(null, "Digite novamente");
			}

		}

	}

	

}
