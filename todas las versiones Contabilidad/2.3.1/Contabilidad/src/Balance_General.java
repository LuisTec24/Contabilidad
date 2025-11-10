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
	double PC=0,PF=0,PD=0,AC=0,AF=0,AD=0;
	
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
			}
		});
		contentPane.add(Volver);	
	}
	
	
	public String[][] BG1(){
		int ud=0;
		String infT[][] = new String[11+(T.Arg.size()/2)][100];
		//activo
		infT[ud][0]="ACTIVO";
		ud=ud+1;
		infT[ud][0]="  Circulante";
		ud=ud+1;
		
		for (int i=0;i<(T.Arg.size()/2);i++) {
			if (	T.nombre.get(i)=="Efectivo"||
					T.nombre.get(i)=="Inversiones Temporales"||
					T.nombre.get(i)=="Mercancías, Inventarios o almacén"||
					T.nombre.get(i)=="Clientes"||
					T.nombre.get(i)=="Documentos Por Cobrar"||
					T.nombre.get(i)=="Deudores Diversos"||
					T.nombre.get(i)=="Anticipo a Proveedores"
						) {
				infT[ud][0]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}	
		}
		
		int ud1=2;
		for (int i=0;i<contador;i++){
			infT[ud1][1]=BC.ResultadosBC.get(i);
			ud1=ud1+1;
			AC=AC+Double.parseDouble(BC.ResultadosBC.get(i));
		}
		infT[contador+1][2]=""+AC;
		
		infT[ud][0]="   No Circulante";
		ud=ud+1;
		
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
		
		int ud2=ud;
		for (int i=0;i<contador;i++){
			infT[ud1][1]=BC.ResultadosBC.get(i);
			ud1=ud1+1;
			AC=AC+Double.parseDouble(BC.ResultadosBC.get(i));
		}
		infT[contador+1][2]=""+AC;
		
		
		
		
		infT[ud][0]="  Diferido";
		ud=ud+1;
//diferido		
		for (int i=0;i<(T.Arg.size()/2);i++) {
		
		if (
				T.nombre.get(i)=="Papeleria Y Utilies"||
				T.nombre.get(i)=="Propaganda Y Publicidad"||
				T.nombre.get(i)=="Primas de Seguros"||
				T.nombre.get(i)=="Rentas Pagadas Por Anticipado"||
				T.nombre.get(i)=="Intereses Pagados Por Anticipado"
				) {
			infT[0][ud]=T.nombre.get(i);
			ud=ud+1;
			contador=contador+1;
		}	
	}

		infT[ud][0]="  TOTAL ACTIVO";
		ud=ud+1;
		
		//------------------------------Pasivo--------------------
		infT[ud][0]="  PASIVO";
		ud=ud+1;
		
		infT[ud][0]="  Circulante";
		ud=ud+1;
		
		for (int i=0;i<(T.Arg.size()/2);i++) {
			
		if (	T.nombre.get(i)=="Provedores"||
				T.nombre.get(i)=="Documentos Por Pagar"||
				T.nombre.get(i)=="Acredores Diversos"||
				T.nombre.get(i)=="Anticipo de Clientes"||
				T.nombre.get(i)=="Impuestos Pendientes de Pago"
				) {
			infT[0][ud]=T.nombre.get(i);
			ud=ud+1;
			contador=contador+1;
		}
	}
		
		infT[ud][0]=" Fijo";
		ud=ud+1;	
		
		for (int i=0;i<(T.Arg.size()/2);i++) {
			
			if (	T.nombre.get(i)=="Hipotecas por Pagar"||
					T.nombre.get(i)=="Acredores Hipotecarios"||
					T.nombre.get(i)=="Documentos Por Pagar a Largo Plazo"||
					T.nombre.get(i)=="Cuentas por Pagar a Largo Plazo"
					) {
				infT[0][ud]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}
		}
		
		infT[ud][0]=" Diferido";
		ud=ud+1;	

for (int i=0;i<(T.Arg.size()/2);i++) {
			
			if (	T.nombre.get(i)=="Rentas Cobradas Por Anticipado"||
					T.nombre.get(i)=="Intereses Cobrados por Anticipado"
					) {
				infT[0][ud]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}
		}
	infT[ud][0]=" Total Pasivo";
	ud=ud+1;
	//-------------------------Capital Contable -------------------------
	infT[ud][0]=" Capital Contable";
	ud=ud+1;	
	
		for (int i=0;i<(T.Arg.size()/2);i++) {
		
			if (	T.nombre.get(i)=="Capital Social"
					) {
				infT[0][ud]=T.nombre.get(i);
				ud=ud+1;
				contador=contador+1;
			}
		}
		
		
		
		return infT;
		}
}
