package calculadoraAgua;

import javax.swing.JOptionPane;

public class Calculadora_de_Agua {
    public static void main(String[] args) {
        boolean programa = true;
        

        // O laço while mantém o programa ativo até que a variável 'programa' seja false
        while (programa) {
            try {
                String opcao = JOptionPane.showInputDialog(null,
                        "Selecione sua opção: \n 1 - Calcular \n 2 - Sair do programa", 
                        "Calculadora de Água",
                        JOptionPane.INFORMATION_MESSAGE);

                // Se o usuário clicar em "Cancelar" ou fechar a janela, o programa encerra suavemente
                if (opcao == null) {
                    break;
                }

                int opcaoSelecionada = Integer.parseInt(opcao);

                if (opcaoSelecionada == 1) {
                    String peso = JOptionPane.showInputDialog(null, "Qual seu peso em KG? Exemplo: 65",
                            "Calculadora de Água", JOptionPane.QUESTION_MESSAGE);
                    
                    if (peso != null) {
                        float pesoConvertido = Float.parseFloat(peso);
                        // Cálculo: 35ml por quilo, dividido por 1000 para converter ml em Litros
                        float calculo = (pesoConvertido * 35) / 1000;
                        
                        // Formatação para exibir apenas duas casas decimais
                        String calculoFormatado = String.format("%.2f", calculo);
                        
                        JOptionPane.showMessageDialog(null, "Você precisa beber " + calculoFormatado + "L de água por dia!",
                                "Calculadora de Água", JOptionPane.INFORMATION_MESSAGE);
                    }

                } else if (opcaoSelecionada == 2) {
                    JOptionPane.showMessageDialog(null, "Programa finalizado. \n Beba água!", "Calculadora de Água",
                            JOptionPane.INFORMATION_MESSAGE);
                    programa = false; // Altera a condição para sair do loop

                } else {
                    // Trata qualquer número diferente de 1 ou 2
                    JOptionPane.showMessageDialog(null, "Opção inválida! Escolha entre a opção 1 ou 2!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                // Caso o usuário digite letras em vez de números, o programa não trava
                JOptionPane.showMessageDialog(null, "Por favor, insira apenas números válidos!", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}