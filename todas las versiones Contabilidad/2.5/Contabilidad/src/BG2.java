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

public class BG2 extends JFrame {
	private JTable table;
	private JPanel contentPane;
	public BG2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 660, 527);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String Balanza[][]  = {{"",""},{"",""}}; //BalanzaComp();
		String titulo[]  = {"Cuentas","C","A","C","A"};
		
		DefaultTableModel mod = new DefaultTableModel(Balanza,titulo);
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setEnabled(false);
		scroll.setBounds(10,8,605,425);
		contentPane.add(scroll);	
		table.setBounds(0, 0, 1, 1);
		
		
		
		JButton Volver = new JButton("Volver");
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			Estados_D_R2 ED = new Estados_D_R2();
			ED.setVisible(true);
			setVisible(false);
				
			}
		});
		Volver.setBounds(10, 444, 108, 33);
		contentPane.add(Volver);
	}

}
