import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Estados_D_R1 extends JFrame {
	private JPanel contentPane;
	Lista Lista = new Lista(); 
	int UD=1;
	double t,t1,dato1=0;
	double r,r1,dato2=0;
	private JTable table;
			BalanzaDeComprobacion BC = new BalanzaDeComprobacion();
		public Estados_D_R1() {
			setResizable(false);
		setTitle("Estados De Resultados");
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		String [][] Tabla =  TablaLlenado();
		String [] titulos = {"cuenta","1","2"};

		DefaultTableModel mod = new DefaultTableModel(Tabla,titulos);
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		contentPane.setLayout(null);
		JScrollPane scroll = new JScrollPane(table);
		scroll.setBounds(10, 11, 414, 208);
		scroll.setEnabled(false);
		contentPane.add(scroll);
		
		table.setBounds(0, 0, 1, 1);
		scroll.setPreferredSize(new Dimension(400,400));
		
		JButton Volver = new JButton("Volver");
		Volver.setBounds(36, 227, 89, 23);
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 
				setVisible(false);
				BC.setVisible(true);
				T.nombre.clear();
			}
		});
		contentPane.add(Volver);
		
		JButton btnNewButton = new JButton("Finalizar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Balance_General BG = new Balance_General();
				BG.setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton.setBounds(285, 227, 89, 23);
		contentPane.add(btnNewButton);	
	}
		
		public String[][] TablaLlenado(){	
			String [][] Tabla = new String[10][100];
			
			//------------Agrega Nombre De Gastos
			
			Tabla[0][0]="Ingresos";
			for (int d=0;d<(T.Arg.size()/2);d++) {
				if (T.nombre.get(d)=="Ingresos X Servicios"	) {
					
						Tabla[UD][0]=T.nombre.get(d);
						
						if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
							Tabla[UD][1]=(BC.ResultadosBC.get(d));
							t=Double.parseDouble(BC.ResultadosBC.get(d));
						}
							else {
								Tabla[UD][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
								t1=Double.parseDouble(BC.ResultadosBC.get(d));
									}
						dato1=dato1+(t+t1);
						UD=UD+1;					
				}	
					}
			Tabla[UD-1][2]=dato1+"";
			
				//------------Agrega Nombre De Gastos
			Tabla[UD][0]="Gastos";
								UD=UD+1;
								
				for (int i=0;i<(T.Arg.size()/2);i++) {
				if(T.nombre.get(i)=="Gastos de Investigacion y Desarrollo"||
				   T.nombre.get(i)=="Gastos en Etapas Preoperativas"||
				   T.nombre.get(i)=="Gastos de Mercadotecnia" ||
				   T.nombre.get(i)=="Gastos De Organizacion" ||
				   T.nombre.get(i)== "Gastos De Instalacion"||						
				   T.nombre.get(i)== "Gastos Pendientes de Pago" ) {
					
					Tabla[UD][0]=T.nombre.get(i);
					
					
					if (Double.parseDouble(BC.ResultadosBC.get(i))>0) {
						Tabla[UD][1]=(BC.ResultadosBC.get(i));
						r=Double.parseDouble(BC.ResultadosBC.get(i));
					}
						else {
							
							Tabla[UD][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(i))));
							r1=(-1*Double.parseDouble(BC.ResultadosBC.get(i)));
								}
					UD=UD+1;
					dato2=dato2+(r+r1);
				}
					}
				Tabla[UD-1][2]=dato2+"";
				double GanPer = dato1-dato2;
				if (GanPer<0) {
					Tabla[UD][0]="Perdida ";
					Tabla[UD][2]=""+(-1*GanPer);	
				}
				else{
					Tabla[UD][0]="Utilidad";	
					Tabla[UD][2]=""+GanPer;	
				}				
			return Tabla;	
			}		
}
/*
ingresos -Gastos
perdida
-(R21-R24)
Utilidad
(R21-R24)
*/