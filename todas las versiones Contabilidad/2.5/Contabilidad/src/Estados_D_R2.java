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

public class Estados_D_R2 extends JFrame {
private JPanel contentPane;
private JTable table;

public Estados_D_R2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 656, 524);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		String Balanza[][]  = EDR2();
		String titulo[]  = {"Cuentas","","","",""};
		
		DefaultTableModel mod = new DefaultTableModel(Balanza,titulo);
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setEnabled(false);
		scroll.setBounds(10,8,605,418);
		contentPane.add(scroll);	
		table.setBounds(0, 0, 1, 1);
		
		JButton Volver = new JButton("Volver");
		Volver.setBounds(23, 443, 93, 31);
		Volver.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
			BalanzaDeComprobacion BC = new BalanzaDeComprobacion();
			BC.setVisible(true);
			setVisible(false);
			}
		});
		contentPane.setLayout(null);
		contentPane.add(Volver);
		
		JButton Siguiente = new JButton("Siguiente");
		Siguiente.setBounds(507, 443, 108, 31);
		Siguiente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				BG2 BG2 = new BG2();
				BG2.setVisible(true);
				setVisible(false);			
			}
		});
		contentPane.add(Siguiente);
	}






public String[][] EDR2(){
	 double Dev,DV=0,Ventas=0,Compras=0,GCompras=0,TotCompras,pas,DVS=0,
	InvI=0,Total=0,InvF=0,CstV=0,gastosf=0,ProF=0,OP=0,OG=0;
	 int UD=0,UD1=0; 
	 BalanzaDeComprobacion BC = new BalanzaDeComprobacion();
	    	
	 	String Tabla[][] = new String[50][100];

//--------------------------------------Ventas-------------------------------------------------
	
Tabla[UD][0]="Ventas";
UD=UD+1;
								
for (int d=0;d<(T.Arg.size()/2);d++) {
	if (T.nombre.get(d)=="Ventas") {
			//si es negativo
			if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
				Tabla[UD1][1]=(BC.ResultadosBC.get(d));
				Ventas=Double.parseDouble(BC.ResultadosBC.get(d));
			}
				else {
					Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
					Ventas=-1*Double.parseDouble(BC.ResultadosBC.get(d));								
						}	
	}}
UD1=UD1+1;

///------------------------------desc Y dev V--------------------------

	for (int d=0;d<(T.Arg.size()/2);d++) {
	if (T.nombre.get(d)=="Dev s/v"||
		T.nombre.get(d)=="Des s/v") {
		
		Tabla[UD][0]=T.nombre.get(d);
		
		//si es negativo
		if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
			Tabla[UD1][1]=(BC.ResultadosBC.get(d));
			Dev=Double.parseDouble(BC.ResultadosBC.get(d));	
		}
			else {		
				Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
				Dev=-1*Double.parseDouble(BC.ResultadosBC.get(d));
					}
		UD1=UD1+1;
		UD=UD+1;
		DV=DV+Dev;
	}
}
	double FVN=0;
	FVN=Ventas-DV;
//--------------------ventas Netas
	
					Tabla[UD][0]="Ventas Netas";
					Tabla[UD1][2]=""+FVN;
					UD=UD+1;
					UD1=UD1+1;

//---------------------------- Compras----//
	for (int d=0;d<(T.Arg.size()/2);d++) {
		if (T.nombre.get(d)=="Compras"){//compras
			Tabla[UD][0]=T.nombre.get(d);
			//si es negativo
			if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
				Tabla[UD1][1]=(BC.ResultadosBC.get(d));
					Compras=Double.parseDouble(BC.ResultadosBC.get(d));	
			}
				else {		
					Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
						Compras=-1*Double.parseDouble(BC.ResultadosBC.get(d));
				}
			UD1=UD1+1;
			UD=UD+1;
		}
	}
	
//---------------------------- G/s/c----//
	for (int d=0;d<(T.Arg.size()/2);d++) {
		if (T.nombre.get(d)=="Gastos de compra"){
			Tabla[UD][0]=T.nombre.get(d);
			//si es negativo
			if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
				Tabla[UD1][1]=(BC.ResultadosBC.get(d));
					GCompras=Double.parseDouble(BC.ResultadosBC.get(d));
					
			}
				else {		
					Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
					GCompras=-1*Double.parseDouble(BC.ResultadosBC.get(d));
					
				}
			UD1=UD1+1;
			UD=UD+1;
		}
	}

//------------------------------Compras Totales--------------
							TotCompras=GCompras+ Compras;
							Tabla[UD][0]="Compras Totales";
							Tabla[UD1][1]=""+TotCompras;
							UD=UD+1;
							UD1=UD1+1;
							
//----------------------------Dev y Des /c--------------------
	
	for (int d=0;d<(T.Arg.size()/2);d++) {
		if (T.nombre.get(d)=="Dev s/c"||T.nombre.get(d)=="Des s/c"){
			Tabla[UD][0]=T.nombre.get(d);
			//si es negativo
			if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
				Tabla[UD1][1]=(BC.ResultadosBC.get(d));
					pas=Double.parseDouble(BC.ResultadosBC.get(d));
			}
				else {		
					Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
					pas=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
				}
			DVS=pas+DVS;
			UD1=UD1+1;
			UD=UD+1;
		}
	}
	
	//--------------------------------Compras Netas -----------------------------------
							double ComprasN; 
							ComprasN=TotCompras- DVS;
							Tabla[UD][0]="Compras Netas";
							Tabla[UD1][2]=""+ ComprasN;
							UD=UD+1;
							UD1=UD1+1;
	
	//--------------------------------inventario Inicial -----------------------------------
	for (int d=0;d<(T.Arg.size()/2);d++) {
		if (T.nombre.get(d)=="Inventario inicial"){
			Tabla[UD][0]=T.nombre.get(d);
			//si es negativo
			if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
				Tabla[UD1][1]=(BC.ResultadosBC.get(d));
					InvI=Double.parseDouble(BC.ResultadosBC.get(d));
			}
				else {		
					Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
					InvI=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
				}
			UD1=UD1+1;
			UD=UD+1;
		}
		}
	
	//----------------------------Total------------------------------
	
							Total=InvI+ComprasN;
							Tabla[UD][0]="Total";
							Tabla[UD1][3]=""+ Total;
							UD=UD+1;
							UD1=UD1+1;
	
	//--------------------------------Inventario Final-----------------------------------
	for (int d=0;d<(T.Arg.size()/2);d++) {
		if (T.nombre.get(d)=="Inventario Final"){
			Tabla[UD][0]=T.nombre.get(d);
			//si es negativo
			if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
				Tabla[UD1][1]=(BC.ResultadosBC.get(d));
					InvF=Double.parseDouble(BC.ResultadosBC.get(d));
			}
				else {		
					Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
					InvF=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
				}
			UD1=UD1+1;
			UD=UD+1;
		}
		}
	
	//-------------------------------------Costo de Ventas----------------
	
								CstV=Total-InvF;
								Tabla[UD][0]="Costo De Ventas";
								Tabla[UD1][3]=""+CstV;
								UD=UD+1;
								UD1=UD1+1;
								
	//-------------------------------------Utilidad en Ventas----------------							
								
								double UeV=FVN-CstV;
								Tabla[UD][0]="Utilidad En Ventas";
								Tabla[UD1][3]=""+UeV;
								UD=UD+1;
								UD1=UD1+1;
	//-------------------------------------Gastos de operacion ----------------
								
	pas=0;
	
			for (int d=0;d<(T.Arg.size()/2);d++) {
if (T.nombre.get(d)=="Gastos de operaciones"||
	T.nombre.get(d)=="Gastos Venta"||
	T.nombre.get(d)=="Gastos Admon"||
	T.nombre.get(d)=="Gastos Financieros"){
	
		Tabla[UD][0]=T.nombre.get(d);
	//si es negativo
		if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
			Tabla[UD1][1]=(BC.ResultadosBC.get(d));
			pas=Double.parseDouble(BC.ResultadosBC.get(d));
		}
		else {		
			Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
			pas=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
				}
		 	gastosf=gastosf+pas;
		 	UD1=UD1+1;
		 	UD=UD+1;
			}
				}
								
	//----------------------productos Financieros
			
			for (int d=0;d<(T.Arg.size()/2);d++) {
if (T.nombre.get(d)=="Productos financieros"){
	Tabla[UD][0]=T.nombre.get(d);
	//si es negativo
		if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
			Tabla[UD1][1]=(BC.ResultadosBC.get(d));
			ProF=Double.parseDouble(BC.ResultadosBC.get(d));
		}
		else {		
			Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
			ProF=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
				}
		 	UD1=UD1+1;
		 	UD=UD+1;
			}
				}
			
	//-----------------Utilidad de Operacion
			
			double UTOp=UeV-gastosf;
			UTOp=UTOp+ProF;
			Tabla[UD][0]="Utilidad de Operacion";
			Tabla[UD1][3]=""+ UTOp;
			UD=UD+1;
			UD1=UD1+1;
			
//-----------------otros Gastos
			
			for (int d=0;d<(T.Arg.size()/2);d++) {
				if (T.nombre.get(d)=="Productos financieros"){
					Tabla[UD][0]=T.nombre.get(d);
					//si es negativo
						if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
							Tabla[UD1][1]=(BC.ResultadosBC.get(d));
							OG=Double.parseDouble(BC.ResultadosBC.get(d));
						}
						else {		
							Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
							OG=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
								}
						 	UD1=UD1+1;
						 	UD=UD+1;
							}
								}
			
//-----------------otros productos
			
			for (int d=0;d<(T.Arg.size()/2);d++) {
				if (T.nombre.get(d)=="Productos financieros"){
					Tabla[UD][0]=T.nombre.get(d);
					//si es negativo
						if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
							Tabla[UD1][1]=(BC.ResultadosBC.get(d));
							OP=Double.parseDouble(BC.ResultadosBC.get(d));
						}
						else {		
							Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
							OP=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
								}
						 	UD1=UD1+1;
						 	UD=UD+1;
							}
								}
			
			//-----------------Utilidades Antes De Impuestos			
			
							double UAI=UTOp-OG;
							UAI=UAI+OP;
							Tabla[UD][0]="Utilidad Antes De Impuestos";
							Tabla[UD1][3]=""+ UAI;
							UD=UD+1;
							UD1=UD1+1;
							
	//-----------------ISR y PTU------------------------
							
							pas=0; double IP=0;
							
					for (int d=0;d<(T.Arg.size()/2);d++) {
								if (T.nombre.get(d)=="Isr"||T.nombre.get(d)=="Ptu"){
									Tabla[UD][0]=T.nombre.get(d);
									//si es negativo
										if (Double.parseDouble(BC.ResultadosBC.get(d))>0) {
											Tabla[UD1][1]=(BC.ResultadosBC.get(d));
											pas=Double.parseDouble(BC.ResultadosBC.get(d));
										}
										else {		
											Tabla[UD1][1]=(""+(-1*Double.parseDouble(BC.ResultadosBC.get(d))));
											pas=-1*Double.parseDouble(BC.ResultadosBC.get(d));		
												}
										 	UD1=UD1+1;
										 	UD=UD+1;
											}
								IP=IP+pas;
												}

							
//---------------------------Utilidad Despues de Impuestos---------------------
					
							double UDI=UAI-IP;					
							Tabla[UD][0]="Utilidad Despues de Impuestos";
							Tabla[UD1][3]=""+ UDI;
							UD=UD+1;
							UD1=UD1+1;
							
	return Tabla;
}}
