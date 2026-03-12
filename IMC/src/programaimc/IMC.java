package programaimc;

import javax.swing.JOptionPane;

public class IMC {
	public static void main(String[] args) {
		boolean fimPrograma = true;

		while (fimPrograma == true) {
			String opçao = JOptionPane.showInputDialog(null, "Digite sua opção: 1 (Calcular IMC), 2 (Sair do Programa)",
					"Programa", JOptionPane.INFORMATION_MESSAGE);
			int escolha = Integer.parseInt(opçao);

			if (escolha >= 3) {
				JOptionPane.showMessageDialog(null, "Opção inválida, tente novamente.", "Programa",
						JOptionPane.WARNING_MESSAGE, null);
				fimPrograma = true;
			}

			if (escolha == 2) {
				JOptionPane.showMessageDialog(null, "Programa finalizado.", "Programa", JOptionPane.WARNING_MESSAGE,
						null);
				fimPrograma = false;
			}

			if (escolha == 1) {
				String peso = JOptionPane.showInputDialog(null, "Qual seu peso?", "Programa",
						JOptionPane.QUESTION_MESSAGE);
				float pesoString = Float.parseFloat(peso);
				String altura = JOptionPane.showInputDialog(null, "Qual sua altura?", "Programa",
						JOptionPane.QUESTION_MESSAGE);
				float alturaString = Float.parseFloat(altura);
				float calculoImc = pesoString / (alturaString * alturaString);

				if (calculoImc < 18.5) {
					JOptionPane.showMessageDialog(null, "Seu IMC é " + calculoImc + " e você está ABAIXO DO PESO.",
							"Programa", JOptionPane.INFORMATION_MESSAGE, null);
					fimPrograma = true;

				} else if (calculoImc >= 18.5 && calculoImc <= 24.9) {
					JOptionPane.showMessageDialog(null, "Seu IMC é " + calculoImc + " e você está com PESO NORMAL.",
							"Programa", JOptionPane.INFORMATION_MESSAGE, null);
					fimPrograma = true;

				} else if (calculoImc >= 25.0 && calculoImc <= 29.9) {
					JOptionPane.showMessageDialog(null, "Seu IMC é " + calculoImc + " e você está com SOBRE PESO.",
							"Programa", JOptionPane.INFORMATION_MESSAGE, null);
					fimPrograma = true;

				} else if (calculoImc >= 30.0 && calculoImc <= 34.9) {
					JOptionPane.showMessageDialog(null,
							"Seu IMC é " + calculoImc + " e você está com OBESIDADE GRAU 1.", "Programa",
							JOptionPane.INFORMATION_MESSAGE, null);
					fimPrograma = true;

				} else if (calculoImc >= 35.0 && calculoImc <= 39.9) {
					JOptionPane.showMessageDialog(null,
							"Seu IMC é " + calculoImc + " e você está com OBESIDADE GRAU 2.", "Programa",
							JOptionPane.INFORMATION_MESSAGE, null);
					fimPrograma = true;

				} else if (calculoImc >= 40.0) {
					JOptionPane.showMessageDialog(null,
							"Seu IMC é " + calculoImc + " e você está com OBESIDADE GRAU 3.", "Programa",
							JOptionPane.INFORMATION_MESSAGE, null);
					fimPrograma = true;

				}

			}

		}

	}
}
