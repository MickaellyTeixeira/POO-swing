

import javax.swing.*;
import java.awt.event.*;

public class Desafio01 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("O Quebra-Gelo");
        JPanel panel = new JPanel();
        
        JTextField txtNome = new JTextField(15);
        JButton btnSaudar = new JButton("Saudar");
        
        btnSaudar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Bem-vindo, " + txtNome.getText());
            }
        });
        
        panel.add(new JLabel("Nome:"));
        panel.add(txtNome);
        panel.add(btnSaudar);
        
        frame.add(panel);
        frame.setSize(300, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}