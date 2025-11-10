import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class T extends JFrame {

	private JPanel contentPane;
	private JTable table;
	public T() {
		Lista Lista = new Lista();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 446);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String titulos[] = { "ID","Cargo", "Abono", "Cargo", "Abono"};
		String informacion[][] =Lista.TT();// obtenemos la informacion de la para ponerla en la tabla
		System.out.println("Despues de llenado: ");	

		DefaultTableModel mod = new DefaultTableModel(informacion,titulos);
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setEnabled(false);
		scroll.setBounds(10,11,424,286);
		contentPane.add(scroll);	
		table.setBounds(0, 0, 1, 1);
		
		JButton btnNewButton = new JButton("continuar");
		btnNewButton.setBounds(301, 373, 89, 23);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Volver");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Panel3 Panel3 = new Panel3();
				Panel3.setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton_1.setBounds(48, 373, 89, 23);
		contentPane.add(btnNewButton_1);
		
		
		
		
		
	}
}
