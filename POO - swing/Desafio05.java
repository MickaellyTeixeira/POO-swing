

import javax.swing.*;
import java.awt.event.*;

public class Desafio05 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Catálogo de Cursos");
        JPanel panel = new JPanel();
        
        String[] cursos = {"Ciência da Computação", "Engenharia", "Medicina"};
        JList<String> listaCursos = new JList<>(cursos);
        listaCursos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JButton btnMatricular = new JButton("Matricular");
        
        btnMatricular.addActionListener(e -> {
            String curso = listaCursos.getSelectedValue();
            if (curso != null) {
                JOptionPane.showMessageDialog(frame, "Matrícula em: " + curso);
            } else {
                JOptionPane.showMessageDialog(frame, "Selecione um curso primeiro!");
            }
        });
        
        panel.add(new JScrollPane(listaCursos));
        panel.add(btnMatricular);
        
        frame.add(panel);
        frame.setSize(500, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}