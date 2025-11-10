package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;


public class TuringSimulator extends JFrame {
    private TuringMachine turingMachine;
    private JTextArea tapeDisplay;
    private JTextArea statusDisplay;
    private JTextField inputField;
    private JComboBox<String> regexSelector;
    private JButton stepButton, runButton, resetButton, testButton;
    private JLabel resultLabel;
    private Timer autoRunTimer;

    public TuringSimulator() {
        setTitle("Simulador de Máquina de Turing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);

        turingMachine = new TuringMachine();
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        add(createTopPanel(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
        add(createRightPanel(), BorderLayout.EAST);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Configuración"));

        JPanel selectorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        selectorPanel.add(new JLabel("Expresión Regular:"));

        RegexValidator.RegexInfo[] list = RegexValidator.getRegexList();
        String[] regexDescriptions = new String[list.length];
        for (int i = 0; i < list.length; i++) {
            regexDescriptions[i] = (i + 1) + ". " + list[i].pattern() + " - " + list[i].description();
        }

        regexSelector = new JComboBox<>(regexDescriptions);
        regexSelector.addActionListener(e -> onRegexSelected());
        selectorPanel.add(regexSelector);
        panel.add(selectorPanel, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(new JLabel("Cadena de Entrada:"));
        inputField = new JTextField(30);
        inputPanel.add(inputField);

        JButton loadButton = new JButton("Cargar");
        loadButton.addActionListener(e -> loadInput());
        inputPanel.add(loadButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Cinta de la Máquina de Turing"));

        tapeDisplay = new JTextArea(8, 50);
        tapeDisplay.setEditable(false);
        tapeDisplay.setFont(new Font("Monospaced", Font.PLAIN, 14));
        tapeDisplay.setBackground(new Color(240, 240, 240));

        panel.add(new JScrollPane(tapeDisplay), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Controles"));

        stepButton = new JButton("Paso a Paso");
        stepButton.setEnabled(false);
        stepButton.addActionListener(e -> stepExecution());

        runButton = new JButton("Ejecutar Automático");
        runButton.setEnabled(false);
        runButton.addActionListener(e -> runAutomatic());

        resetButton = new JButton("Reiniciar");
        resetButton.setEnabled(false);
        resetButton.addActionListener(e -> reset());

        testButton = new JButton("Probar Ejemplos");
        testButton.addActionListener(e -> testExamples());

        resultLabel = new JLabel("");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));

        panel.add(stepButton);
        panel.add(runButton);
        panel.add(resetButton);
        panel.add(testButton);
        panel.add(resultLabel);
        return panel;
    }

    private JPanel createRightPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Estado de la Máquina"));
        panel.setPreferredSize(new Dimension(300, 0));

        statusDisplay = new JTextArea(20, 20);
        statusDisplay.setEditable(false);
        statusDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));

        panel.add(new JScrollPane(statusDisplay), BorderLayout.CENTER);
        return panel;
    }

    private void onRegexSelected() {
        int index = regexSelector.getSelectedIndex();
        RegexValidator.RegexInfo info = RegexValidator.getRegexList()[index];

        if (info.examples().length > 0) inputField.setText(info.examples()[0]);

        statusDisplay.setText("Expresión Regular: " + info.pattern() + "\n" +
                "Descripción: " + info.description() + "\n\n" +
                "Ejemplos válidos:\n");
        for (String example : info.examples()) statusDisplay.append("  • " + example + "\n");
    }

    private void loadInput() {
        String input = inputField.getText().trim();
        int regexIndex = regexSelector.getSelectedIndex();

        turingMachine = new TuringMachine();
        RegexValidator.configureMachine(turingMachine, regexIndex);
        turingMachine.initialize(input);

        updateDisplay();

        stepButton.setEnabled(true);
        runButton.setEnabled(true);
        resetButton.setEnabled(true);
        resultLabel.setText("");

        statusDisplay.append("\n\n=== SIMULACIÓN INICIADA ===\nCadena de entrada: \"" + input + "\"\n");
    }

    private void stepExecution() {
        if (turingMachine.isRunning()) {
            boolean canContinue = turingMachine.step();
            updateDisplay();
            if (!canContinue) finishExecution();
        }
    }

    private void runAutomatic() {
        stepButton.setEnabled(false);
        runButton.setEnabled(false);

        autoRunTimer = new Timer(500, (ActionEvent e) -> {
            if (turingMachine.isRunning()) {
                boolean canContinue = turingMachine.step();
                updateDisplay();
                if (!canContinue) {
                    autoRunTimer.stop();
                    finishExecution();
                }
            } else {
                autoRunTimer.stop();
                finishExecution();
            }
        });
        autoRunTimer.start();
    }

    private void reset() {
        if (autoRunTimer != null && autoRunTimer.isRunning()) autoRunTimer.stop();
        String input = inputField.getText().trim();
        turingMachine.reset(input);
        updateDisplay();
        stepButton.setEnabled(true);
        runButton.setEnabled(true);
        resultLabel.setText("");
    }

    private void updateDisplay() {
        if (turingMachine.getTape() != null) {
            tapeDisplay.setText(
                    turingMachine.getTape().getVisualRepresentation() +
                            "\n\n" + turingMachine.getStatusInfo()
            );
        }
        statusDisplay.append("Paso " + turingMachine.getStepCount() + ": " +
                turingMachine.getCurrentState().getName() + "\n");

        // Si la máquina ya no corre y aún no deshabilitamos botones, forzamos cierre formal
        if (!turingMachine.isRunning() && (stepButton.isEnabled() || runButton.isEnabled())) {
            finishExecution(); // asegura que SIEMPRE salga el mensaje final
        }
    }


    private void finishExecution() {
        stepButton.setEnabled(false);
        runButton.setEnabled(false);

        String msg = turingMachine.isAccepted() ? "✓ CADENA ACEPTADA" : "✗ CADENA RECHAZADA";

        // Etiqueta grande (ya la tenías)
        resultLabel.setText(turingMachine.isAccepted() ? "✓ ACEPTADA" : "✗ RECHAZADA");
        resultLabel.setForeground(turingMachine.isAccepted() ? new Color(0,150,0) : new Color(200,0,0));

        // 1) Mostrar también en el panel de la cinta
        if (turingMachine.getTape() != null) {
            tapeDisplay.append("\n----------------------------------------\n");
            tapeDisplay.append("RESULTADO FINAL: " + msg + "\n");
        }

        // 2) Bitácora
        statusDisplay.append("\n=== SIMULACIÓN TERMINADA ===\n");
        statusDisplay.append("Resultado: " + (turingMachine.isAccepted() ? "ACEPTADA" : "RECHAZADA") + "\n");

        // 3) (Opcional pero recomendado) Diálogo emergente claro
        JOptionPane.showMessageDialog(this, msg, "Resultado de la simulación",
                turingMachine.isAccepted() ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
    }


    private void testExamples() {
        int regexIndex = regexSelector.getSelectedIndex();
        RegexValidator.RegexInfo info = RegexValidator.getRegexList()[regexIndex];

        StringBuilder results = new StringBuilder();
        results.append("\n=== PRUEBA DE EJEMPLOS ===\n");
        results.append("Expresión: ").append(info.pattern()).append("\n\n");

        for (String example : info.examples()) {
            TuringMachine testTM = new TuringMachine();
            RegexValidator.configureMachine(testTM, regexIndex);
            testTM.initialize(example);
            boolean result = testTM.run(1000);
            results.append("\"").append(example).append("\" → ")
                    .append(result ? "✓ ACEPTADA" : "✗ RECHAZADA").append("\n");
        }

        statusDisplay.append(results.toString());
        JOptionPane.showMessageDialog(this,
                "Se han probado " + info.examples().length + " ejemplos.\n" +
                        "Revisa el panel de estado para ver los resultados.",
                "Prueba Completada",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
