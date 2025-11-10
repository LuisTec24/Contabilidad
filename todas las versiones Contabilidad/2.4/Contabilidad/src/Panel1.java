import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;

public class Panel1 extends JFrame {
	private JPanel contentPane;
	public double numerototal=0;
	public static double NasT;
	public double cont=1;
	public static int UD=0;
	// si es de servicios es 1
	// si es de () es 2
	
	public static void main(String[] args) {

	EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Panel1 frame = new Panel1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
public Panel1() {
	
	setForeground(Color.WHITE);
	setBackground(Color.WHITE);
	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(500, 200, 207, 223);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(-16, 0, 221, 198);
		contentPane.add(panel);
		panel.setLayout(null);
		JButton Otro = new JButton("Comercial");
		Otro.setBounds(53, 92, 125, 38);
		panel.add(Otro);
		
		JButton Servicios = new JButton("De Servicios");
		Servicios.setBounds(53, 23, 125, 38);
		panel.add(Servicios);
		
		Servicios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UD=1;
				Panel2 Panel2 = new  Panel2();
				Panel2.setVisible(true);
				setVisible(false);
				}
		});
		
		Otro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//int input = JOptionPane.showConfirmDialog(null, "Quieres eliminar los Datos Anteriores?");
				UD=2;
				Panel2 Panel2 = new  Panel2();
				Panel2.setVisible(true);
				setVisible(false);		
			}
		});
	}
}