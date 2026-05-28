

import javax.swing.*;
import java.awt.event.*;

public class Desafio07 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cadastro UNIVASF");
        JPanel panel = new JPanel();
        
        // Define o Layout Manager como BoxLayout na vertical
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        JTextField txtNome = new JTextField(25);
        String[] campusOptions = {"Juazeiro", "Petrolina", "Salgueiro", "Serra da Capivara"};
        JComboBox<String> cmbCampus = new JComboBox<>(campusOptions);
        JCheckBox chkTermos = new JCheckBox("Aceito os termos");
        JButton btnSalvar = new JButton("Registrar");
        
        btnSalvar.addActionListener(e -> {
            if (chkTermos.isSelected()) {
                String msg = txtNome.getText() + " salvo no campus " + cmbCampus.getSelectedItem();
                JOptionPane.showMessageDialog(frame, msg);
            } else {
                JOptionPane.showMessageDialog(frame, "Você precisa aceitar os termos primeiro.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        panel.add(new JLabel("Nome Completo:"));
        panel.add(txtNome);
        panel.add(new JLabel("Campus:"));
        panel.add(cmbCampus);
        panel.add(chkTermos);
        panel.add(btnSalvar);
        
        frame.add(panel);
        frame.setSize(250, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}