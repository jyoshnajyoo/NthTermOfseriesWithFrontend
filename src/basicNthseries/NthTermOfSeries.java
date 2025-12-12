package basicNthseries;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class NthTermOfSeries extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField n;
	private JTextField Nth;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					NthTermOfSeries frame = new NthTermOfSeries();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public NthTermOfSeries() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel l2 = new JLabel("Nth Term of Series App");
		l2.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
		l2.setBounds(68, 10, 282, 34);
		contentPane.add(l2);
		
		JLabel number = new JLabel("Enter a Number");
		number.setFont(new Font("Tahoma", Font.PLAIN, 18));
		number.setBounds(31, 76, 141, 29);
		contentPane.add(number);
		
		n = new JTextField();
		n.setFont(new Font("Tahoma", Font.PLAIN, 18));
		n.setBounds(182, 73, 217, 41);
		contentPane.add(n);
		n.setColumns(10);
		
		JButton b1 = new JButton("Nth term");
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String num =n.getText();
				int number=Integer.parseInt(num);
				int term = (number*(number+1))/2;
				Nth.setText("The " + number + " th term of the series is " + term + ".");
			}
		});
		b1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		b1.setBounds(163, 129, 122, 34);
		contentPane.add(b1);
		
		Nth = new JTextField();
		Nth.setFont(new Font("Tahoma", Font.PLAIN, 18));
		Nth.setBounds(75, 173, 337, 66);
		contentPane.add(Nth);
		Nth.setColumns(10);

	}

}
