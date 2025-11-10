import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Button;
import java.awt.Color;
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



public class Panel2 extends JFrame {
	public int PasAct,AbonoCargo;
	public double Precio;
	
	public String verificarcom1, verificarcom2;
	public static void main(String[] args) {
	EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Panel2 frame = new Panel2();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public double Precios; //Variables Globales (color azul en Eclipse)
	int i=0,f=0,g=0;
	int NumAs=0,NA;
	private JPanel contentPane;
	JTextField CPrec;
	String js;
	private final JCheckBox CCred = new JCheckBox("A Credito");
	 private JTextField PCredito;
	 private final JLabel lblAsiento = new JLabel("N Asiento");
	 private JTextField NumAsiento;
public Panel2() {
		CalYCompB llamada = new CalYCompB();
		///////////////////////////termina la declaracion de valores////////////////////////////////////////
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 165);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		JComboBox MasMenos = new JComboBox();
		MasMenos.setForeground(new Color(0, 0, 0));
		MasMenos.setBackground(Color.WHITE);
		MasMenos.setMaximumRowCount(5);
		MasMenos.setBounds(20, 94, 82, 25);
		MasMenos.setModel(new DefaultComboBoxModel(new String[] {"Selecciona","+","-"}));
		MasMenos.setToolTipText("+,-");
		contentPane.add(MasMenos);
		JComboBox NomCuent = new JComboBox();
		NomCuent.setForeground(new Color(0, 0, 0));
		NomCuent.setBackground(Color.WHITE);
		NomCuent.setMaximumRowCount(5);
		NomCuent.setBounds(20, 50, 167, 25);
		NomCuent.setModel(new DefaultComboBoxModel(new String[] {"Selecciona","Efectivo","Inversiones Temporales","Mercancías, Inventarios o almacén","Clientes","Documentos Por Cobrar","Deudores Diversos","Anticipo a Proveedores","Terrenos","Edificios","Mobiliario Y Equipo","Equipo de Computo","Equipo de Entrega","Depositos de Garantia","Inversiones Permanentes",
		"Gastos de Investigacion y Desarrollo","Gastos en Etapas Preoperativas","Gastos de Mercadotecnia","Gastos De Organizacion","Gastos De Instalacion","Papeleria Y Utilies","Propaganda Y Publicidad","Primas de Seguros","Rentas Pagadas Por Anticipado","Intereses Pagados Por Anticipado",
	
		"Provedores","Documentos Por Pagar","Acredores Diversos","Anticipo de Clientes","Gastos Pendientes de Pago","Impuestos Pendientes de Pago","Hipotecas por Pagar, Acredores Hipotecarios","Documentos Por Pagar a Largo Plazo","Cuentas por Pagar a Largo Plazo","Rentas Cobradas Por Anticipado","Intereses Cobrados por Anticipado"}));	
		NomCuent.setToolTipText("Ac,Ps");
		contentPane.add(NomCuent);
		JLabel EtiquetaP2 = new JLabel("Ingresa la cantidad");
		EtiquetaP2.setBounds(234, 8, 141, 21);
		contentPane.add(EtiquetaP2);
		CPrec = new JTextField();
		CPrec.setBounds(214, 30, 161, 21);
		contentPane.add(CPrec);
		CPrec.setColumns(10);
		JLabel lblNewLabel = new JLabel("Aumenta o Disminuye la cuenta");
		lblNewLabel.setBounds(20, 80, 167, 14);
		contentPane.add(lblNewLabel);
		JLabel lblNewLabel_1 = new JLabel("Que Cuenta es");
		lblNewLabel_1.setBounds(20, 30, 127, 14);
		contentPane.add(lblNewLabel_1);
		PCredito = new JTextField();
		PCredito.setBounds(280, 70, 50, 20);
		contentPane.add(PCredito);
		PCredito.setColumns(10);
		CCred.setBounds(200, 70, 72, 20);
		contentPane.add(CCred);
		JLabel lblNewLabel_2 = new JLabel("Porcentaje a credito");
		lblNewLabel_2.setBounds(224, 55, 127, 14);
		contentPane.add(lblNewLabel_2);
		NumAsiento = new JTextField();
		NumAsiento.setBounds(73, 8, 29, 20);
		contentPane.add(NumAsiento);
		NumAsiento.setColumns(10);
		
		NumAsiento.setText("1");
		CPrec.setText("0");
		PCredito.setText("0");
		/*termina la creacion de elementos*/
		PCredito.setEnabled(false);
		
		Button button = new Button("Guardar");
		button.addActionListener(new ActionListener(){//accion boton
			public void actionPerformed(ActionEvent e) {
				
				
				
				
				
				verificarcom1= NomCuent.getSelectedItem().toString();
				int id=llamada.Id(verificarcom1);
				verificarcom2= MasMenos.getSelectedItem().toString();
				setVisible(false);
				
				String NTexto=CPrec.getText();					
				Precio =Double.parseDouble(NTexto);
				String NumA=NumAsiento.getText();					
				NA =Integer.parseInt(NumA);
				
				 PasAct = llamada.CerooUno(verificarcom1);//verifica si el grupo que escogio es activo o pasivo 0 pasivo
				 AbonoCargo=llamada.AumDis(PasAct,verificarcom2);	// si es 0 Abono  ,1 cargo
				 
				 System.out.println("nombre"+verificarcom1);
				 System.out.println("ID"+id);
				 System.out.println("Precio"+Precio);
				 System.out.println("AbonoCargo"+AbonoCargo);
				 System.out.println("Numero de Asiento"+NA);
				 
				 
				 
				 
				 
				  
				 MetodosM e1 = new MetodosM(AbonoCargo,verificarcom1,Precio);
				 Lista Lista =new Lista();
				 Lista.ejemploLista.add(e1);
				CPrec.setText("0");
				PCredito.setText("0");
				NumAsiento.setText(""+NA);
				MasMenos.setSelectedIndex(0);
				NomCuent.setSelectedIndex(0);
					setVisible(true);
			}
		});		
		button.setBounds(342, 94, 82, 25);
		contentPane.add(button);
		lblAsiento.setBounds(20, 3, 123, 31);
		contentPane.add(lblAsiento);
		
		JButton btnNewButton = new JButton("Descartar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Panel1 P1 =new Panel1();	
				P1.setVisible(true);
				setVisible(false);		
			}
		});
		btnNewButton.setBounds(160, 95, 112, 23);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_3 = new JLabel("%");
		lblNewLabel_3.setBounds(340, 72, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		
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
