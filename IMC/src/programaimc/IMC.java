package programaimc;

import javax.swing.JOptionPane;

public class IMC {
    public static void main(String[] args) {
        // Inicializamos como true para o loop começar
        boolean continuar = true;

        while (continuar) {
            try {
                String opcao = JOptionPane.showInputDialog(null, 
                    "Escolha uma opção:\n1 - Calcular IMC\n2 - Sair",
                    "Calculadora de IMC", JOptionPane.QUESTION_MESSAGE);

                // Se o usuário clicar em cancelar ou fechar a janela
                if (opcao == null) {
                    break; 
                }

                int escolha = Integer.parseInt(opcao);

                if (escolha == 1) {
                    // Entrada de dados
                    String strPeso = JOptionPane.showInputDialog("Digite seu peso (ex: 70.5):");
                    String strAltura = JOptionPane.showInputDialog("Digite sua altura (ex: 1.75):");

                    float peso = Float.parseFloat(strPeso);
                    float altura = Float.parseFloat(strAltura);

                    // Cálculo do IMC
                    float resultadoImc = peso / (altura * altura);
                    
                    // Formata para 2 casas decimais
                    String imcFormatado = String.format("%.2f", resultadoImc);
                    String classificacao = "";

                    // Lógica de classificação
                    if (resultadoImc < 18.5) {
                        classificacao = "ABAIXO DO PESO";
                    } else if (resultadoImc <= 24.9) {
                        classificacao = "PESO NORMAL";
                    } else if (resultadoImc <= 29.9) {
                        classificacao = "SOBREPESO";
                    } else if (resultadoImc <= 34.9) {
                        classificacao = "OBESIDADE GRAU 1";
                    } else if (resultadoImc <= 39.9) {
                        classificacao = "OBESIDADE GRAU 2";
                    } else {
                        classificacao = "OBESIDADE GRAU 3";
                    }

                    JOptionPane.showMessageDialog(null, 
                        "Seu IMC é: " + imcFormatado + "\nClassificação: " + classificacao,
                        "Resultado", JOptionPane.INFORMATION_MESSAGE);

                } else if (escolha == 2) {
                    JOptionPane.showMessageDialog(null, "Programa finalizado.", "Sair", JOptionPane.INFORMATION_MESSAGE);
                    continuar = false;
                } else {
                    JOptionPane.showMessageDialog(null, "Opção inválida! Digite 1 ou 2.", "Erro", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException e) {
                // Caso o usuário digite letras ou deixe vazio
                JOptionPane.showMessageDialog(null, "Por favor, insira apenas números válidos.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}