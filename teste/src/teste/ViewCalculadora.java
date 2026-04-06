package teste;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ViewCalculadora {

	private JFrame frame;
	private JTextField textNumero1;
	private JTextField textNumero2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
        	System.err.println(ex);
        } catch (InstantiationException ex) {
        	System.err.println(ex);
        } catch (IllegalAccessException ex) {
        	System.err.println(ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        	System.err.println(ex);
        }
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ViewCalculadora window = new ViewCalculadora();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public ViewCalculadora() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Calculadora");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setBounds(100, 100, 388, 305);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNumero1 = new JLabel("Numero 1:");
		lblNumero1.setBounds(87, 73, 70, 14);
		frame.getContentPane().add(lblNumero1);
		
		textNumero1 = new JTextField();
		textNumero1.setBounds(87, 98, 86, 29);
		frame.getContentPane().add(textNumero1);
		textNumero1.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Numero 2:");
		lblNewLabel_1_1.setBounds(87, 150, 59, 14);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JButton btnSoma = new JButton("Soma");
		btnSoma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Integer numero1 = Integer.parseInt(textNumero1.getText());
				Integer numero2 = Integer.parseInt(textNumero2.getText());
				Integer soma = numero1 + numero2;
				JOptionPane.showMessageDialog(null, "Resultado: " + soma, "Resultado da Soma", JOptionPane.INFORMATION_MESSAGE, null);
			}
		});
		btnSoma.setBounds(251, 78, 89, 23);
		frame.getContentPane().add(btnSoma);
		
		JButton btnSubtracao = new JButton("Subtração");
		btnSubtracao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Integer numero1 = Integer.parseInt(textNumero1.getText());
				Integer numero2 = Integer.parseInt(textNumero2.getText());
				Integer subtracao = numero1 - numero2;
				JOptionPane.showMessageDialog(null, "Resultado: " + subtracao, "Resultado da Subtração", JOptionPane.INFORMATION_MESSAGE, null);
			}
		});
		btnSubtracao.setBounds(251, 112, 89, 23);
		frame.getContentPane().add(btnSubtracao);
		
		JButton btnVezes = new JButton("Multiplicação");
		btnVezes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Integer numero1 = Integer.parseInt(textNumero1.getText());
				Integer numero2 = Integer.parseInt(textNumero2.getText());
				Integer multiplicacao = numero1 * numero2;
				JOptionPane.showMessageDialog(null, "Resultado: " + multiplicacao, "Resultado da multiplicação", JOptionPane.INFORMATION_MESSAGE, null);
			}
		});
		btnVezes.setBounds(251, 146, 111, 23);
		frame.getContentPane().add(btnVezes);
		
		JButton btnDivisão = new JButton("Divisão");
		btnDivisão.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Float numero1 = Float.parseFloat(textNumero1.getText());
				Float numero2 = Float.parseFloat(textNumero2.getText());
				Float divisao = numero1 / numero2;
				Float resto = numero1 % numero2;
				if (numero1 == 0|| numero2 == 0) {
					JOptionPane.showMessageDialog(null, "Não é possível fazer divisão com 0!", "Resultado da Divisão", JOptionPane.WARNING_MESSAGE, null);
				} else {
					JOptionPane.showMessageDialog(null, "Resultado: " + divisao + "\nResto: " + resto, "Resultado da Divisão", JOptionPane.INFORMATION_MESSAGE, null);
				}
			}
		});
		btnDivisão.setBounds(251, 181, 89, 23);
		frame.getContentPane().add(btnDivisão);
		
		textNumero2 = new JTextField();
		textNumero2.setBounds(87, 175, 86, 29);
		frame.getContentPane().add(textNumero2);
		textNumero2.setColumns(10);
	}
}
