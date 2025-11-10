import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Button;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.nio.file.ReadOnlyFileSystemException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JSeparator;
import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Panel2 extends JFrame {
	public int PasAct,AbonoCargo;
	public double Precio;
	
	public String verificarcom1, verificarcom2;
	public double Precios; //Variables Globales (color azul en Eclipse)
	int i=0,f=0,g=0,Credito;
	int NumAs=0,NA;
	private JPanel contentPane;
	JTextField CPrec;
	String js;
	
     private final JCheckBox CCred = new JCheckBox("");
	 private JTextField PCredito;
	 private final JLabel lblAsiento = new JLabel("N Asiento");
	 private JTextField NumAsiento;
public Panel2() {
	setTitle("Cuentas");
	setResizable(false);
		Lista Lista =new Lista();
		CalYCompB llamada = new CalYCompB();
		Panel1 P1 =new Panel1();
		///////////////////////////termina la declaracion de valores////////////////////////////////////////
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(400, 250, 435, 165);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JComboBox MasMenos = new JComboBox();
		MasMenos.setBounds(20, 94, 82, 25);
		MasMenos.setForeground(new Color(0, 0, 0));
		MasMenos.setBackground(Color.WHITE);
		MasMenos.setMaximumRowCount(5);
		MasMenos.setModel(new DefaultComboBoxModel(new String[] {"Selecciona","+","-"}));
		MasMenos.setToolTipText("+,-");
		contentPane.add(MasMenos);
		JComboBox NomCuent = new JComboBox();
		NomCuent.setBounds(10, 52, 167, 25);
		NomCuent.setForeground(new Color(0, 0, 0));
		NomCuent.setBackground(SystemColor.text);
		NomCuent.setMaximumRowCount(5);
		if (Panel1.UD==1) {
			//"Gastos Admon","Gastos Venta","Capital Social",
			NomCuent.setModel(new DefaultComboBoxModel(new String[] {"Selecciona",
					"Efectivo","Inversiones Temporales","Mercancías, Inventarios o almacén","Clientes","Documentos Por Cobrar","Deudores Diversos","Anticipo a Proveedores","Terrenos","Edificios","Mobiliario Y Equipo","Equipo de Computo","Equipo de Entrega","Depositos de Garantia","Inversiones Permanentes",
			"Gastos de Investigacion y Desarrollo","Gastos en Etapas Preoperativas","Gastos de Mercadotecnia","Gastos De Organizacion","Gastos De Instalacion","Papeleria Y Utilies","Propaganda Y Publicidad","Primas de Seguros","Rentas Pagadas Por Anticipado","Intereses Pagados Por Anticipado",
			"Gastos Admon","Gastos Venta","Iva Acreditable",
		
			"Iva x Pagar","Provedores","Documentos Por Pagar","Acredores Diversos","Anticipo de Clientes","Gastos Pendientes de Pago","Impuestos Pendientes de Pago","Hipotecas por Pagar", "Acredores Hipotecarios","Documentos Por Pagar a Largo Plazo","Cuentas por Pagar a Largo Plazo","Rentas Cobradas Por Anticipado","Intereses Cobrados por Anticipado","Ingresos X Servicios","Capital Social"}));
			
		}else {
			NomCuent.setModel(new DefaultComboBoxModel(new String[] {"Selecciona",
					
			"Efectivo","Inversiones Temporales","Mercancías, Inventarios o almacén","Clientes","Documentos Por Cobrar","Deudores Diversos","Anticipo a Proveedores","Terrenos","Edificios","Mobiliario Y Equipo","Equipo de Computo","Equipo de Entrega","Depositos de Garantia","Inversiones Permanentes",
			"Gastos de Investigacion y Desarrollo","Gastos en Etapas Preoperativas","Gastos de Mercadotecnia","Gastos De Organizacion","Gastos De Instalacion","Papeleria Y Utilies","Propaganda Y Publicidad","Primas de Seguros","Rentas Pagadas Por Anticipado","Intereses Pagados Por Anticipado",
			"Gastos Admon","Gastos Venta","Iva Acreditable","Gastos Financieros",
				"Compras",
				"Dev s/v",
				"Des s/v",
				
				"Gastos de compra", 
				"Inventario inicial",
				"Inventario final", 
				"Gastos de operaciones", 
				"Otros gastos", 
				
				"Otros productos",
				"Productos financieros",
				
				
				
				
				"Dev s/c",
			    "Des s/c",
			    "Ventas",
			    "Isr",
				"Ptu",
			    "Iva x Pagar","Provedores","Documentos Por Pagar","Acredores Diversos","Anticipo de Clientes","Gastos Pendientes de Pago","Impuestos Pendientes de Pago","Hipotecas por Pagar", "Acredores Hipotecarios","Documentos Por Pagar a Largo Plazo","Cuentas por Pagar a Largo Plazo","Rentas Cobradas Por Anticipado","Intereses Cobrados por Anticipado","Ingresos X Servicios","Capital Social"}));
		}	
		
		NomCuent.setToolTipText("Activo,Pasivo");
		contentPane.add(NomCuent);
		JLabel EtiquetaP2 = new JLabel("Ingresa la cantidad");
		EtiquetaP2.setFont(new Font("Yu Gothic UI Semibold", Font.PLAIN, 12));
		EtiquetaP2.setBounds(234, 0, 123, 31);
		contentPane.add(EtiquetaP2);
		CPrec = new JTextField();
		CPrec.setHorizontalAlignment(SwingConstants.LEFT);
		CPrec.setBounds(244, 27, 106, 21);
		CPrec.setBorder(null);
		contentPane.add(CPrec);
		CPrec.setColumns(10);
		JLabel lblNewLabel = new JLabel("Aumenta o Disminuye la cuenta");
		lblNewLabel.setFont(new Font("Yu Gothic UI Semibold", Font.PLAIN, 12));
		lblNewLabel.setBounds(5, 78, 177, 14);
		contentPane.add(lblNewLabel);
		JLabel lblNewLabel_1 = new JLabel("Que Cuenta es");
		lblNewLabel_1.setFont(new Font("Yu Gothic UI Semibold", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(10, 34, 82, 14);
		contentPane.add(lblNewLabel_1);
		PCredito = new JTextField();
		PCredito.setHorizontalAlignment(SwingConstants.CENTER);
		PCredito.setBackground(Color.WHITE);
		PCredito.setBorder(null);
		PCredito.setBounds(258, 70, 34, 20);
		contentPane.add(PCredito);
		PCredito.setColumns(10);
		CCred.setEnabled(false);
		CCred.setBackground(Color.WHITE);
		CCred.setBounds(240, 70, 21, 20);
		contentPane.add(CCred);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBackground(Color.BLACK);
		separator_1.setBounds(64, 26, 42, 2);
		contentPane.add(separator_1);
		
		JLabel lblNewLabel_2 = new JLabel("Porcentaje a credito");
		lblNewLabel_2.setFont(new Font("Yu Gothic UI Semibold", Font.PLAIN, 12));
		lblNewLabel_2.setBounds(230, 55, 127, 14);
		contentPane.add(lblNewLabel_2);
		NumAsiento = new JTextField();
		NumAsiento.setHorizontalAlignment(SwingConstants.LEFT);
		NumAsiento.setForeground(SystemColor.windowBorder);
		NumAsiento.setBorder(null);
		NumAsiento.setBounds(80, 4, 40, 21);
		contentPane.add(NumAsiento);
		NumAsiento.setColumns(10);
		
		
		JLabel lblNewLabel_3 = new JLabel("%");
		lblNewLabel_3.setBounds(296, 72, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(242, 50, 106, 2);
		separator.setBackground(Color.BLACK);
		contentPane.add(separator);
		
		JLabel GuardarNom = new JLabel("Guardar");
		GuardarNom.setBackground(Color.WHITE);
		GuardarNom.setBounds(236, 101, 52, 10);
		contentPane.add(GuardarNom);
		GuardarNom.setHorizontalAlignment(SwingConstants.CENTER);
		GuardarNom.setFont(new Font("Dubai Medium", Font.PLAIN, 15));
		GuardarNom.setForeground(SystemColor.text);
		
		JLabel Finaliza = new JLabel("Finalizar");
		Finaliza.setHorizontalAlignment(SwingConstants.CENTER);
		Finaliza.setForeground(Color.WHITE);
		Finaliza.setFont(new Font("Dubai Medium", Font.PLAIN, 15));
		Finaliza.setBackground(Color.WHITE);
		Finaliza.setBounds(331, 102, 69, 10);
		contentPane.add(Finaliza);
		
		JPanel Guardar = new JPanel();
		Guardar.setCursor(new Cursor(HAND_CURSOR));
		Guardar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				verificarcom1= NomCuent.getSelectedItem().toString();
				int id=llamada.Id(verificarcom1);//les otorga una id respecto a su nombre
				
				
				verificarcom2= MasMenos.getSelectedItem().toString();//OBTIENE EL DATO
				setVisible(false);
				
				String NTexto=CPrec.getText();//obtiene el dato					
				Precio =Double.parseDouble(NTexto);//pasa a doble 
				String NumA=NumAsiento.getText();//obtiene el dato					
				NA =Integer.parseInt(NumA);//lo pasa a entero
				
				 PasAct = llamada.CerooUno(verificarcom1);//verifica si el grupo que escogio es activo o pasivo 0 pasivo
				 AbonoCargo=llamada.AumDis(PasAct,verificarcom2);	// si es 0 Abono  ,1 cargo
				
				 
				 String Selecc=PCredito.getText();					
				 Credito =Integer.parseInt(Selecc);//esta desactivado
				 
				 //--------------------si hay espacios en blanco---------
				 
			if(verificarcom1==null||Precio<=0||NTexto==null||AbonoCargo==9||NumA==null||NA==0) {
				JOptionPane.showMessageDialog(null, "Error Favor de llenar Los Datos");
				setVisible(true);
				
					}
			else if (CCred.isSelected() &&Credito<=0||Credito>100){
				JOptionPane.showMessageDialog(null, "Favor de Ingresar el un Porcentaje Mayor a 0 y menor a 100 ");
				setVisible(true);
						}else if (CCred.isSelected()) {

					double porc=Precio*(Credito/100);
					Precio=Precio-porc;
					MetodosM e1 = new MetodosM(AbonoCargo,verificarcom1,Precio,id,NA);
					Lista.ejemploLista.add(e1);
					System.out.println("nombre"+verificarcom1);
						System.out.println("ID"+id);
					System.out.println("Precio"+Precio);
					System.out.println("AbonoCargo"+AbonoCargo);
					System.out.println("Numero de Asiento"+NA);
					CCred.setSelected(false);
					PCredito.setEnabled(false);
				  }
						else {
					  
					 System.out.println("nombre"+verificarcom1);
					 System.out.println("ID"+id);
					 System.out.println("Precio"+Precio);
					 System.out.println("AbonoCargo"+AbonoCargo);
					 System.out.println("Numero de Asiento"+NA);				

				 MetodosM e1 = new MetodosM(AbonoCargo,verificarcom1,Precio,id,NA);
				 Lista.ejemploLista.add(e1);
				 
				 CPrec.setText("0");
				 PCredito.setText("0");
				 NumAsiento.setText(NumA);
				 MasMenos.setSelectedIndex(0);
				 NomCuent.setSelectedIndex(0);
									setVisible(true);
									
			}
				
			}
		});
		Guardar.setBorder(new CompoundBorder());
		Guardar.setBackground(new Color(145, 172, 223));
		
		Guardar.setBounds(226, 94, 83, 25);
		contentPane.add(Guardar);
		
		JPanel Finalizar = new JPanel();
		Guardar.setCursor(new Cursor(HAND_CURSOR));
		
		Finalizar.addMouseListener(new MouseAdapter() { 
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Panel3 Panel3 = new Panel3();
				Panel3.setVisible(true);
				setVisible(false);
			
			}
		});
		
		Finalizar.setBackground(new Color(145, 172, 223));
		Finalizar.setBounds(323, 94, 82, 25);
		contentPane.add(Finalizar);
	
		
		NumAsiento.setText("0");
		CPrec.setText("0");
		PCredito.setText("0");
		
		/*termina la creacion de elementos*/
		PCredito.setEnabled(false);
		
		lblAsiento.setFont(new Font("Yu Gothic UI Semibold", Font.PLAIN, 12));
		lblAsiento.setBounds(10, 0, 123, 31);
		contentPane.add(lblAsiento);
		
		JSeparator separator_2 = new JSeparator();
		separator_2.setBackground(Color.BLACK);
		separator_2.setBounds(260, 90, 50, 2);
		contentPane.add(separator_2);
		
		CCred.addActionListener(new ActionListener()//verificacion Credito
 {
			public void actionPerformed(ActionEvent e) {
				if (CCred.isSelected()) {
					PCredito.setEnabled(true);
				}
				else {
					PCredito.setEnabled(false);	
				}
			}
		});

	}//Constructor 2
	}//clase
