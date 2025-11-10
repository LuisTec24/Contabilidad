import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Color;

public class Panel1 extends JFrame {
	private JPanel contentPane;
	public double numerototal=0;
	public static double NasT;
	public double cont=1;
	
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
		
		JButton btnNewButton = new JButton("Crea Asientos");
		btnNewButton.setBounds(35, 41, 114, 30);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Panel2 Panel2 = new  Panel2();
				Panel2.setVisible(true);
				setVisible(false);			}
		});
		contentPane.setLayout(null);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Elimina Un Asiento");
		btnNewButton_1.setBounds(35, 90, 114, 23);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Resultado");
		btnNewButton_2.setBounds(35, 132, 114, 23);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Panel3 Panel3 = new Panel3();
				Panel3.setVisible(true);
				setVisible(false);
			}
		});
		contentPane.add(btnNewButton_2);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(-16, 0, 221, 198);
		contentPane.add(panel);
	}
}