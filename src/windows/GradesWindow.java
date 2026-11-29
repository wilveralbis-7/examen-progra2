package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        // Datos iniciales (mock data)
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        // Panel inferior con MyPanel y BaseTheme
        MyPanel bottomPanel = new MyPanel(baseTheme, 10, new BorderLayout(0, 10));

        MyPanel formPanel = new MyPanel(baseTheme, 10, new GridLayout(1, 2, 10, 0));
        MyTextField subjectField = new MyTextField("Materia", baseTheme);
        MyTextField gradeField = new MyTextField("Nota (0 - 100)", baseTheme);
        formPanel.add(subjectField);
        formPanel.add(gradeField);

        MyPanel actionsPanel = new MyPanel(baseTheme, 10, new FlowLayout(FlowLayout.LEFT, 10, 0));
        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        MyButton removeButton = new MyButton("Borrar", baseTheme, 10);
        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);

        JLabel averageLabel = new JLabel();
        averageLabel.setForeground(baseTheme.textOverColor());
        averageLabel.setFont(baseTheme.font(Font.BOLD, 14));

        Runnable refreshAverage = () -> {
            if (table.getRowCount() == 0) {
                averageLabel.setText("No hay notas");
            } else {
                averageLabel.setText(String.format("%.2f", table.getAverage()));
            }
        };
        refreshAverage.run();

        addButton.addActionListener(e -> {
            String subject = subjectField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (subject.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "La materia no puede estar vacía.",
                        "Error de validación",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            try {
                int grade = Integer.parseInt(gradeText);
                if (grade < 0 || grade > 100) {
                    JOptionPane.showMessageDialog(
                            this,
                            "La nota debe ser un número entero entre 0 y 100.",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                table.addRow(new Object[] { subject, grade });
                subjectField.setText("");
                gradeField.setText("");
                refreshAverage.run();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "La nota debe ser un número entero válido.",
                        "Error de validación",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        removeButton.addActionListener(e -> {
            boolean removed = table.removeSelectedRow();
            if (!removed) {
                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona una fila para borrar.",
                        "Aviso",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }
            refreshAverage.run();
        });

        averageButton.addActionListener(e -> refreshAverage.run());

        actionsPanel.add(addButton);
        actionsPanel.add(removeButton);
        actionsPanel.add(averageButton);
        actionsPanel.add(averageLabel);

        bottomPanel.add(formPanel, BorderLayout.NORTH);
        bottomPanel.add(actionsPanel, BorderLayout.SOUTH);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}