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
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;

public class BalanzaDeComprobacion extends JFrame {
	
	private JTable table;
	private JPanel contentPane;
	T T = new T();
	public BalanzaDeComprobacion() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 654, 447);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String Balanza[][]  = BalanzaComp();
		String titulo[]  = {"1","2","3","4","5"};
		
		DefaultTableModel mod = new DefaultTableModel(Balanza,titulo);
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setEnabled(false);
		scroll.setBounds(10,8,605,355);
		contentPane.add(scroll);	
		table.setBounds(0, 0, 1, 1);
		
		JButton Siguente = new JButton("Siguiente");
		Siguente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		Siguente.setBounds(502, 374, 89, 23);
		contentPane.add(Siguente);
		JButton Volver = new JButton("Volver");
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				T.setVisible(true);
				setVisible(false);
				T.Arg.clear();
			}
		});
		Volver.setBounds(20, 374, 89, 23);
		contentPane.add(Volver);	
	}
	
	public String[][] BalanzaComp(){	
	String infT[][] = new String[10][100];
		int UD=0;
	System.out.println("contador"+T.Arg.size());
	
	for (int i=0;i<=T.Arg.size();i++){
		if (i>0){
		if (i%2!=0) {
			System.out.println("no es par");
			System.out.println(T.Arg.get(i-1));
			infT[UD][1]=T.Arg.get(i-1);
			  }
		  else {
		  System.out.println("si es par");
		  infT[UD][2]=T.Arg.get(i-1);
		  UD=UD+1;
		}
	}}
	return infT;	
	}
}