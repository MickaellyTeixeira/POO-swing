

import javax.swing.*;
import java.awt.event.*;

public class Desafio04 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Registro de Logs");
        JPanel panel = new JPanel();
        
        String[] niveis = {"INFO", "AVISO", "ERRO"};
        JComboBox<String> comboNivel = new JComboBox<>(niveis);
        JTextArea areaTexto = new JTextArea(5, 28);
        
        comboNivel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selecionado = (String) comboNivel.getSelectedItem();
                areaTexto.append("Log gerado: " + selecionado + "\n");
            }
        });
        
        panel.add(new JLabel("Nível:"));
        panel.add(comboNivel);
        panel.add(new JScrollPane(areaTexto));
        
        frame.add(panel);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}