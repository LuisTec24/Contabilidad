import java.awt.Dimension;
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
import javax.swing.JTextField;

public class T extends JFrame {
	int V=0; 
	private JPanel contentPane;
	private JTable table;
	private JTextField Sum;
	double suma = 0;
	int contador=0;
	int ko=1;
	public static List<String> Arg = new ArrayList<String>();
	 
	public void Validar() {
			double renglon = 0;
			for (;ko<=10;ko++) {
				if(table.getValueAt(ko,V).toString().equals("")||table.getValueAt(ko,V).equals(null)){// si entra termina				
				}
				else {
		    	  renglon = Double.parseDouble(table.getValueAt(ko,V).toString()); //pasa datos   
		          suma = suma+renglon; //suma datos y incrementa y se repite otra ves en la misma linea
		}
			 }
	} 
	
	public T() {
	
		Lista Lista = new Lista();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 709, 381);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		int largo =Lista.Num();
		String [] titulos = new String[largo];
		String informacion[][] =Lista.TT();
		
		Sum = new JTextField();
		Sum.setBounds(462, 308, 43, 20);
		contentPane.add(Sum);
		Sum.setColumns(10);
		
		System.out.println("Despues de llenado: ");	

		DefaultTableModel mod = new DefaultTableModel(informacion,titulos);
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		contentPane.add(table);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setEnabled(false);
		scroll.setBounds(10,11,673,286);
		contentPane.add(scroll);	
		table.setBounds(0, 0, 1, 1);
		scroll.setPreferredSize(new Dimension(400,400));
		
		
		JButton btnNewButton = new JButton("continuar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			for(int i=1;i<=table.getColumnCount();i++) {
				try {
					Validar();	
				}
				catch(Exception e1) {
					V=V+1;
					ko=1;
					System.out.print("");
					System.out.println("la suma es ="+suma);//
					datos(suma);
					suma=0;
					System.out.println("largo"+Arg.size());
			}
				}
			System.out.println("dato 1 de 1"+Arg.get(0));
			BalanzaDeComprobacion Bal1 = new BalanzaDeComprobacion();
			Bal1.setVisible(true);
			setVisible(false);
			}	
		});
		btnNewButton.setBounds(283, 308, 89, 23);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Volver");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Panel3 Panel3 = new Panel3();
				Panel3.setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton_1.setBounds(95, 308, 89, 23);
		contentPane.add(btnNewButton_1);
	}
	
	public void datos(double suma) {
		Arg.add(" "+suma);
		System.out.println("datos la suma es "+suma);//k
		contador = contador+1;
	}
	
}
