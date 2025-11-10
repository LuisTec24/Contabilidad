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
		setBounds(100, 100, 456, 643);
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
		scroll.setBounds(10,11,424,548);
		contentPane.add(scroll);	
		
		JButton T = new JButton("Continuar");
		T.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {	
				setVisible(false);
			}
		});
		T.setBounds(288, 570, 89, 23);
		contentPane.add(T);
		
		JButton Volver = new JButton("Regresar");
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Panel1 Panel1 = new Panel1();
				setVisible(false);
				Panel1.setVisible(true);
			}
		});
		Volver.setBounds(37, 570, 89, 23);
		contentPane.add(Volver);
		//obtener datos de precio\
	//pasar nombre precio ,abonocargo
		
		
		
		
	}
}
