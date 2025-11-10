import java.awt.BorderLayout;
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


// Realizar los Estados de R 1,2 Y balance General 1,2

public class BalanzaDeComprobacion extends JFrame {
	public double dato,dato2,Resultado=0;
	public static List<String> ResultadosBC = new ArrayList<String>();
	private JTable table;
	private JPanel contentPane;
	T T = new T();
	public BalanzaDeComprobacion() {
		setResizable(false);
		Lista Lista = new Lista();
		setTitle("Balanza De Comprobacion");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 654, 447);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		String Balanza[][]  = BalanzaComp();
		String titulo[]  = {"Cuentas","C","A","C","A"};
		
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
				if (Panel1.UD==1) {
					
					Estados_D_R1 Estado_R1 = new Estados_D_R1();//1
					setVisible(false);
					Estado_R1.setVisible(true);
					System.out.println("Resultado de la lista largo    "+ ResultadosBC.size());
				}else {
					
					Estados_D_R2 Estado_R2 = new Estados_D_R2();//2
					setVisible(false);
					Estado_R2.setVisible(true);
					System.out.println("Resultado de la lista largo    "+ ResultadosBC.size());
				}
			}
		});
		
		
		Siguente.setBounds(502, 374, 89, 23);
		contentPane.add(Siguente);
		JButton Volver = new JButton("Volver");
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				T.setVisible(true);
				setVisible(false);
				T.nombre.clear();
				T.Arg.clear();//limpia la lista
			//	Lista.nombre.clear();//limpia la lista de nombres
				
			}
		});
		Volver.setBounds(20, 374, 89, 23);
		contentPane.add(Volver);	
	}
	

	
	
	
	/*-----------------------agregar al jtable--------------------*/

	public String[][] BalanzaComp(){
		
	String infT[][] = new String[60][100];
		int UD=0;
		
		for(int d=0;d<(T.Arg.size()/2);d++) {
			System.out.println("nombre"+T.nombre.get(d));
			System.out.println("el largo de la lista es de "+T.nombre.size());
        	infT[d][0]=T.nombre.get(d);
			}
						//-------------------------agrega-----prec si Es Cargo o Abono
	for (int i=0;i<=T.Arg.size();i++){    
		if (i>0){
			
			if (i%2!=0) {
								System.out.println("no es par");
						dato= Double.valueOf(T.Arg.get(i-1));
				        System.out.println("Dato "+dato);
				        	infT[UD][1]=T.Arg.get(i-1);
			
			}
			else {  
			  					System.out.println("si es par");
			  			dato2= Double.valueOf(T.Arg.get(i-1));
			  			System.out.println("Dato 2    "+dato2);
			  				infT[UD][2]=T.Arg.get(i-1);
			  					UD=UD+1;
								
		}//else
			
			//----------------------------agrega-----prec Final
			if(i%2!=0){}
			else {
				Resultado=dato-dato2;
					System.out.println("Resultado 12    "+ Resultado);
					ResultadosBC.add(Resultado+"");
					
						if (Resultado>0) {
							infT[UD-1][3]=(""+Resultado);
							
						}
							else {
								infT[UD-1][4]=(""+(-1*Resultado));
									}
					}
	}//>0//
		}
	return infT;	
	}
}