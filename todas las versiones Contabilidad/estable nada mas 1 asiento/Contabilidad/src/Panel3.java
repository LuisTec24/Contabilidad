import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Panel3 extends JFrame {
	private JPanel contentPane;
	private JTable table;
 
	public Panel3() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 456, 440);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	
		String titulos[] = { "Cargo", "Abono", "Cargo", "Abono"};
		Lista Lista =new Lista();
		String informacion[][] =Lista.obtieneMariz();// obtenemos la informacion de la BD
		System.out.println("Despues de llenado: ");	

		DefaultTableModel mod = new DefaultTableModel(informacion,titulos);
		
		table = new JTable(mod);
		table.setBounds(10, 11, 244, -120);
		contentPane.add(table);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setBounds(10,11,424,358);
		contentPane.add(scroll);	
		
		JButton T = new JButton("Continuar");
		T.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {	
				setVisible(false);
			}
		});
		T.setBounds(325, 380, 89, 23);
		contentPane.add(T);
		//obtener datos de precio\
	//pasar nombre precio ,abonocargo
		
		
		
		
	}
	
}
