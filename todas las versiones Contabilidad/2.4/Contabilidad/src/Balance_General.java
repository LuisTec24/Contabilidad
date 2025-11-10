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

public class Balance_General extends JFrame {
	double PC=0,PF=0,PD=0,AC=0,AF=0,AD=0,TA,TP,TC,C;
	
	private JPanel contentPane;
	private JTable table;
	BalanzaDeComprobacion BC= new BalanzaDeComprobacion();
	
	T T= new T();
	int contador=0;
	public Balance_General() {
	
		BalanzaDeComprobacion BC= new BalanzaDeComprobacion();
		setResizable(false);
		setTitle("Balance General");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 564, 458);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		String Balanza[][]  = BG1();
		String titulo[]  = {"","","",""};
		
		DefaultTableModel mod = new DefaultTableModel(Balanza,titulo);
		table = new JTable(mod);
		table.setEnabled(false);
		table.setBounds(10, 11, 244, -120);
		contentPane.setLayout(null);
		JScrollPane scroll =new JScrollPane(table);
		scroll.setBounds(10, 8, 508, 355);
		scroll.setEnabled(false);
		contentPane.add(scroll);	
		
		JButton Volver = new JButton("Volver");
		Volver.setBounds(10, 385, 98, 23);
		Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Estados_D_R1 ER1 = new Estados_D_R1();
				ER1.setVisible(true);
				setVisible(false);
				
				//mod.getDataVector().removeAllElements();
				//table.updateUI();
				
			}
		});
		contentPane.add(Volver);	
	}
	
	
	
	//---------------construccion de la tabla--------------//
	public String[][] BG1(){
		int ud=0;
		String infT[][] = new String[2*(11+(T.Arg.size()/2))][100];
		//Activo
		infT[ud][0]="ACTIVO";
		ud=ud+1;
		infT[ud][0]="  Circulante";
		ud=ud+1;
		
		
		//-------------Nombre
		for (int i=0;i<(T.Arg.size()/2);i++) {
			if (	T.nombre.get(i)=="Efectivo"||
					T.nombre.get(i)=="Inversiones Temporales"||
					T.nombre.get(i)=="Mercancías, Inventarios o almacén"||
					T.nombre.get(i)=="Clientes"||
					T.nombre.get(i)=="Documentos Por Cobrar"||
					T.nombre.get(i)=="Deudores Diversos"||
					T.nombre.get(i)=="Anticipo a Proveedores"||
					T.nombre.get(i)=="Iva Acreditable"
						) {
				
				infT[ud][0]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}	
		}//------- Precio
		
		int ud1=2;
		int contCi=0;
		for (;contCi<contador;contCi++){
			
			if(Double.parseDouble(BC.ResultadosBC.get(contCi))>0) {
				AC=AC+Double.parseDouble(BC.ResultadosBC.get(contCi));
				infT[ud1][1]=BC.ResultadosBC.get(contCi);
			}else {
				AC=AC+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
				infT[ud1][1]=""+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
			}
			ud1=ud1+1;
		}
		
		infT[ud1-1][2]=""+AC;
		
		infT[ud][0]="   No Circulante";
		ud=ud+1;
		ud1=ud1+1;
		
		//-------------- No Circulante
		for (int i=0;i<(T.Arg.size()/2);i++) {
			if (
					T.nombre.get(i)=="Terrenos"||
					T.nombre.get(i)=="Edificios"||
					T.nombre.get(i)=="Mobiliario Y Equipo"||
					T.nombre.get(i)=="Equipo de Computo"||
					T.nombre.get(i)=="Equipo de Entrega"||
					T.nombre.get(i)=="Depositos de Garantia"||
					T.nombre.get(i)=="Inversiones Permanentes"
					) {
				
				infT[ud][0]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}	
		}
		for (;contCi<contador;contCi++){
			if(Double.parseDouble(BC.ResultadosBC.get(contCi))>0) {
				infT[ud1][1]=BC.ResultadosBC.get(contCi);
				AF=AF+Double.parseDouble(BC.ResultadosBC.get(contCi));	
			}else {
				infT[ud1][1]=""+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
				AF=AF+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));	
			}
			ud1=ud1+1;
		}
		infT[ud1-1][2]=""+AF;
		infT[ud][0]="  Diferido";
		
		ud=ud+1;
		ud1=ud1+1;
		
//diferido		
		for (int i=0;i<(T.Arg.size()/2);i++) {
		if (
				T.nombre.get(i)=="Papeleria Y Utilies"||
				T.nombre.get(i)=="Propaganda Y Publicidad"||
				T.nombre.get(i)=="Primas de Seguros"||
				T.nombre.get(i)=="Rentas Pagadas Por Anticipado"||
				T.nombre.get(i)=="Intereses Pagados Por Anticipado"
				) {
			infT[ud][0]=T.nombre.get(i);
			ud=ud+1;
			contador=contador+1;
		}
		System.out.print(T.nombre.get(i));
		System.out.print(BC.ResultadosBC.get(i));
	}
		
		for (;contCi<contador;contCi++){
			if(Double.parseDouble(BC.ResultadosBC.get(contCi))>=0) {
				infT[ud1][1]=BC.ResultadosBC.get(contCi);
				AD=AD+Double.parseDouble(BC.ResultadosBC.get(contCi));
					
			}else {
				infT[ud1][1]=""+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
				AD=AD+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));	
			}
			ud1=ud1+1;
		}
		
		infT[ud1-1][2]=""+AD;
		TA=AC+AF+AD;
		infT[ud1][3]=""+TA;
		infT[ud][0]="  TOTAL ACTIVO";
		
		ud=ud+1;
		ud1=ud1+1;
		
		//------------------------------Pasivo--------------------
		infT[ud][0]="  PASIVO";
		ud=ud+1;
		ud1=ud1+1;
		
		infT[ud][0]="  Circulante";
		ud=ud+1;
		ud1=ud1+1;
		
		for (int i=0;i<(T.Arg.size()/2);i++) {
			if (T.nombre.get(i)=="Provedores"||
				T.nombre.get(i)=="Documentos Por Pagar"||
				T.nombre.get(i)=="Acredores Diversos"||
				T.nombre.get(i)=="Anticipo de Clientes"||
				T.nombre.get(i)=="Impuestos Pendientes de Pago"||
				T.nombre.get(i)=="Iva x Pagar"
				) {
			
				infT[ud][0]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			
		}
	}
		
		for (;contCi<contador;contCi++){
			if(Double.parseDouble(BC.ResultadosBC.get(contCi))>0) {
				PC=PC+Double.parseDouble(BC.ResultadosBC.get(contCi));
				infT[ud1][1]=BC.ResultadosBC.get(contCi);
			}else {
				PC=PC+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
				infT[ud1][1]=""+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
			}
			ud1=ud1+1;
		}
		
		infT[ud1-1][2]=""+PC;
		infT[ud][0]=" Fijo";
		
		ud=ud+1;
		ud1=ud1+1;
		
		for (int i=0;i<(T.Arg.size()/2);i++) {
			if (	T.nombre.get(i)=="Hipotecas por Pagar"||
					T.nombre.get(i)=="Acredores Hipotecarios"||
					T.nombre.get(i)=="Documentos Por Pagar a Largo Plazo"||
					T.nombre.get(i)=="Cuentas por Pagar a Largo Plazo"
					) {
				infT[ud][0]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}
		}
		
		for (;contCi<contador;contCi++){
			if(Double.parseDouble(BC.ResultadosBC.get(contCi))>0) {
				PF=PF+Double.parseDouble(BC.ResultadosBC.get(contCi));
				infT[ud1][1]=BC.ResultadosBC.get(contCi);
			}else {
				PF=PF+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
				infT[ud1][1]=""+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
			}
			ud1=ud1+1;
		}
		
		infT[ud1-1][2]=""+PF;
		
		infT[ud][0]=" Diferido";
		ud=ud+1;
		ud1=ud1+1;

for (int i=0;i<(T.Arg.size()/2);i++) {
			
			if (	T.nombre.get(i)=="Rentas Cobradas Por Anticipado"||
					T.nombre.get(i)=="Intereses Cobrados por Anticipado"
					) {
				infT[ud][0]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}
		}

	for (;contCi<contador;contCi++){
		if(Double.parseDouble(BC.ResultadosBC.get(contCi))>0) {
			PD=PD+Double.parseDouble(BC.ResultadosBC.get(contCi));
			infT[ud1][1]=BC.ResultadosBC.get(contCi);
		}else {
			PD=PD+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
			infT[ud1][1]=""+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi)));
		}
		ud1=ud1+1;
		}
	
	infT[ud1-1][2]=""+PD;
	
	TP=PC+PF+PD;
	infT[ud][3]=""+TP;
	infT[ud][0]=" Total Pasivo";
	
	ud=ud+1;
	ud1=ud1+1;
	
	//-------------------------Capital Contable -------------------------
	infT[ud][0]="Capital Contable";
	ud=ud+1;	
	ud1=ud1+1;
	
	for (int i=0;i<(T.Arg.size()/2);i++) {
		if (T.nombre.get(i)=="Capital Social") {
			infT[ud][0]=T.nombre.get(i);
			ud=ud+1;
			contador=contador+1;
		}
	}
		
	for (;contCi<contador;contCi++){
		if(Double.parseDouble(BC.ResultadosBC.get(contCi+1))>0) {
			C=Double.parseDouble(BC.ResultadosBC.get(contCi+1));
			infT[ud1][1]=BC.ResultadosBC.get(contCi+1);
		}else {
			C=(-1*Double.parseDouble(BC.ResultadosBC.get(contCi+1)));
			infT[ud1][1]=""+(-1*Double.parseDouble(BC.ResultadosBC.get(contCi+1)));
		}
		ud1=ud1+1;
		}
		Estados_D_R1 EDR = new Estados_D_R1();
		infT[ud][0]="Estados De Resultados";
		infT[ud1][1]=""+EDR.GanPer;
		ud1=ud1+1;
		ud=ud+1;	
	
		infT[ud][0]="Total Capital";
		TC=EDR.GanPer+C;
		infT[ud1][1]=""+TC;
		
		ud1=ud1+1;
		ud=ud+1;

		infT[ud][0]="Total Capital + Pasivo";
		infT[ud1][1]=""+(TP+TC);
		
		return infT;
		}
}
