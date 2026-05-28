

import javax.swing.*;
import java.awt.event.*;

public class Desafio06 {
    // Variável estática interna para controle do progresso dentro do main
    private static int progresso = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Processamento");
        JPanel panel = new JPanel();
        
        JProgressBar barra = new JProgressBar(0, 100);
        barra.setStringPainted(true);
        JButton btnIniciar = new JButton("Baixar Dados");
        
        btnIniciar.addActionListener(e -> {
            btnIniciar.setEnabled(false);
            progresso = 0;
            barra.setValue(0);
            
            Timer timer = new Timer(50, null);
            timer.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent evt) {
                    progresso += 5;
                    barra.setValue(progresso);
                    if (progresso >= 100) {
                        timer.stop();
                        btnIniciar.setEnabled(true);
                        JOptionPane.showMessageDialog(frame, "Download concluído!");
                    }
                }
            });
            timer.start();
        });
        
        panel.add(barra);
        panel.add(btnIniciar);
        
        frame.add(panel);
        frame.setSize(250, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}