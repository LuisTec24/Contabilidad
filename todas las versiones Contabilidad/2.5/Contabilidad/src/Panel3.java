import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Panel3 extends JFrame {
	private JPanel contentPane;
	private JTable table;
 
	public Panel3() {
		setResizable(false);
		setTitle("Asientos");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 456, 643);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
	
		String titulos[] = { "No Asiento","Cargo", "Abono", "Cargo", "Abono"};
		Lista Lista =new Lista();
		String informacion[][] =Lista.TA();// obtenemos la informacion de la BD
		System.out.println("Despues de llenado: ");	

		DefaultTableModel mod = new DefaultTableModel(informacion,titulos);
		
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setEnabled(false);
		scroll.setBounds(10,11,424,548);
		contentPane.add(scroll);	
		
		JButton T = new JButton("Continuar");
		T.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {	
				setVisible(false);
				T T  = new T();
				T.setVisible(true);
			}
		});
		
		T.setBounds(288, 570, 89, 23);
		contentPane.add(T);
		
		JButton Volver = new JButton("Regresar");
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Panel2 Panel2 = new Panel2();
				setVisible(false);
				Panel2.setVisible(true);
				BalanzaDeComprobacion.ResultadosBC.clear();				
				
			}
		});
		
		Volver.setBounds(37, 570, 89, 23);
		contentPane.add(Volver);
		//obtener datos de precio\
	//pasar nombre precio ,abonocargo
		
		
		
		
	}
}
