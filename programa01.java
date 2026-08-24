package projeto1;
import javax.swing.*;
import java.awt.event.*;

public class programa01 {
    public static void main(String[] args) {
        JFrame janela = new JFrame("programa");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setBounds(100, 100, 400, 300);
        janela.setLayout(null);
        
        JLabel nome = new JLabel("Temperatura: ");
        nome.setBounds(50, 30, 100, 30);
        
        JTextField t1 = new JTextField();
        t1.setBounds(150, 30, 100, 30);
        
        JButton b1 = new JButton("Celsius → Fahrenheit");
        b1.setBounds(50, 80, 180, 30);
        
        JButton b2 = new JButton("Fahrenheit → Celsius");
        b2.setBounds(50, 120, 180, 30);
        
        b1.addActionListener(new ActionListener(){
        	@Override
        	public void actionPerformed(ActionEvent e) {
        	double celsius = Double.parseDouble(t1.getText());
        	double fahrenheit = (celsius * 9 / 5) + 32;
        	JOptionPane.showMessageDialog(janela, "Resultado: " + fahrenheit + " °F");
        	}
        });
        b1.addActionListener(new ActionListener(){
        	@Override
        	public void actionPerformed(ActionEvent e) {
        		double fahrenheit = Double.parseDouble(t1.getText());
        		double celsius = (fahrenheit - 32) + 5 / 9;
        		JOptionPane.showMessageDialog(janela, "Resultado: " + fahrenheit + " °F");
        	}
        	
        });
        
        
        janela.add(nome);
        janela.add(t1);
        janela.add(b1);
        janela.add(b2);
        janela.setVisible(true);
    }
}