
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class MedicoView extends JFrame {

    // Labels para cada consultoria
    private JLabel[] consultoriasLabels = new JLabel[9];
    private JTextArea diagnosticoArea;

    // Mock de prioridades
    private String[] prioridades = {"EMERGÊNCIA", "URGENCIA", "NORMAL"};
    private Random rand = new Random();

    public MedicoView() {
        setTitle("Painel do Médico (Interface Avançada)");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        diagnosticoArea = new JTextArea(5, 40);
        diagnosticoArea.setLineWrap(true);
        diagnosticoArea.setWrapStyleWord(true);

        // Painel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- Painel de consultorias ---
        JPanel consultoriasPanel = new JPanel(new GridLayout(3, 3, 10, 10));

        for (int i = 0; i < 9; i++) {
            int consultoriaNum = i + 1;
            consultoriasLabels[i] = new JLabel("Consultoria " + consultoriaNum + ": (vazia)");
            consultoriasLabels[i].setOpaque(true);
            consultoriasLabels[i].setHorizontalAlignment(SwingConstants.CENTER);
            consultoriasLabels[i].setBackground(Color.LIGHT_GRAY);
            consultoriasLabels[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            consultoriasPanel.add(consultoriasLabels[i]);
        }

        // --- Painel de ações ---
        JButton chamarButton = new JButton("Chamar Próximo");
        JButton finalizarButton = new JButton("Finalizar Atendimento");

        JPanel actionsPanel = new JPanel();
        actionsPanel.add(chamarButton);
        actionsPanel.add(finalizarButton);

        // --- Diagnóstico ---
        JPanel diagnosticoPanel = new JPanel(new BorderLayout());
        diagnosticoPanel.add(new JLabel("Diagnóstico do paciente selecionado:"), BorderLayout.NORTH);
        diagnosticoPanel.add(new JScrollPane(diagnosticoArea), BorderLayout.CENTER);

        // --- Adiciona ao mainPanel ---
        mainPanel.add(consultoriasPanel, BorderLayout.NORTH);
        mainPanel.add(diagnosticoPanel, BorderLayout.CENTER);
        mainPanel.add(actionsPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // === Ações mock ===
        chamarButton.addActionListener(e -> {
            // Escolhe uma consultoria aleatória
            int idx = rand.nextInt(9);
            String prioridade;

            if (idx < 3) prioridade = "EMERGÊNCIA";
            else if (idx < 6) prioridade = "URGENCIA";
            else prioridade = "NORMAL";

            consultoriasLabels[idx].setText("Consultoria " + (idx+1) + ": Paciente Exemplo (" + prioridade + ")");
            consultoriasLabels[idx].setBackground(Color.CYAN);
            diagnosticoArea.setText("(Mock) Médico atende paciente da consultoria " + (idx+1) +
                    " com prioridade " + prioridade);
        });

        finalizarButton.addActionListener(e -> {
            diagnosticoArea.setText("");
            // Limpa todos os highlights
            for (JLabel label : consultoriasLabels) {
                label.setBackground(Color.LIGHT_GRAY);
            }
            JOptionPane.showMessageDialog(this, "(Mock) Atendimento finalizado!");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MedicoView().setVisible(true));
    }
}
