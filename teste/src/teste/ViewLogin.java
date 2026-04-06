package teste;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ViewLogin {

	private JFrame frame;
	private JTextField textUsuario;
	private JTextField textSenha;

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
					ViewLogin window = new ViewLogin();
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
	public ViewLogin() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Login");
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblUsuário = new JLabel("Usuário");
		lblUsuário.setBounds(139, 87, 46, 14);
		frame.getContentPane().add(lblUsuário);
		
		textUsuario = new JTextField();
		textUsuario.setBounds(139, 107, 153, 29);
		frame.getContentPane().add(textUsuario);
		textUsuario.setColumns(10);
		
		JLabel lblSenha = new JLabel("Senha");
		lblSenha.setBounds(139, 152, 46, 14);
		frame.getContentPane().add(lblSenha);
		
		textSenha = new JTextField();
		textSenha.setBounds(139, 177, 153, 29);
		frame.getContentPane().add(textSenha);
		textSenha.setColumns(10);
		
		JButton btnMostrar = new JButton("Entrar");
		btnMostrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (verificador(textUsuario.getText(), textSenha.getText())) {
					JOptionPane.showMessageDialog(null, "Bem-vindo!!!", "Login realizado", JOptionPane.INFORMATION_MESSAGE, null);
				} else {
					JOptionPane.showMessageDialog(null, "Login errado!!!", "Login não realizado!", JOptionPane.WARNING_MESSAGE, null);
				}
			}
		});
		btnMostrar.setBounds(174, 227, 89, 23);
		frame.getContentPane().add(btnMostrar);
		
	}
	public boolean verificador(String usuario, String senha) {
		return usuario.equals("Miguel") && senha.equals("12345");
	}
}
