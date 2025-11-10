import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Estados_D_R1 extends JFrame {

	private JPanel contentPane;
	
	public Estados_D_R1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton Volver = new JButton("Volver");
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BalanzaDeComprobacion BC = new BalanzaDeComprobacion(); 
				setVisible(false);
				BC.setVisible(true);
			}
		});
		Volver.setBounds(36, 227, 89, 23);
		contentPane.add(Volver);
	}
}
