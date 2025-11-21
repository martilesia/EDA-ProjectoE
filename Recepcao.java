import javax.swing.*;
import java.awt.*;

public class Recepcao extends JFrame {

    public Recepcao() {

        setTitle("Recepcao");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 750);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245));

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel patientInfoTitle = createSectionTitle("Informações do Paciente");
        contentPanel.add(patientInfoTitle);
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createLabel("Nome Completo"));
        contentPanel.add(createTextField("Digite o nome completo", 35));
        contentPanel.add(Box.createVerticalStrut(15));

        JPanel dualPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        dualPanel.setOpaque(false);
        dualPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        dualPanel.setMaximumSize(new Dimension(470, 70));

        JPanel dobPanel = new JPanel();
        dobPanel.setLayout(new BoxLayout(dobPanel, BoxLayout.Y_AXIS));
        dobPanel.setOpaque(false);
        dobPanel.add(createLabel("Data de Nascimento"));
        dobPanel.add(createTextField("", 35));
        dualPanel.add(dobPanel);

        JPanel sexPanel = new JPanel();
        sexPanel.setLayout(new BoxLayout(sexPanel, BoxLayout.Y_AXIS));
        sexPanel.setOpaque(false);
        sexPanel.add(createLabel("Sexo"));
        sexPanel.add(createComboBox(new String[] { "Selecione", "Masculino", "Feminino" }, "Selecione"));
        dualPanel.add(sexPanel);

        contentPanel.add(dualPanel);
        contentPanel.add(Box.createVerticalStrut(30));

        JLabel healthInfoTitle = createSectionTitle("Informações de Saúde");
        contentPanel.add(healthInfoTitle);
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createLabel("Sintomas"));
        contentPanel.add(createTextArea("Descreva os sintomas do paciente", 100));
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createLabel("Doenças Preexistentes"));
        contentPanel.add(createTextArea("Ex: Diabetes, Hipertensão, Asma", 100));
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createLabel("Prioridades"));
        contentPanel.add(createComboBox(new String[] {
                "Selecione o nível de prioridade",
                "Baixa", "Média", "Alta", "Urgente"
        }, "Selecione o nível de prioridade"));

        contentPanel.add(Box.createVerticalGlue());
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));

        JButton registerButton = createFooterButton("Registar", new Color(100, 150, 170));
        JButton advanceButton = createFooterButton("Gerar Senha", new Color(100, 150, 170));

        footerPanel.add(registerButton);
        footerPanel.add(advanceButton);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // ---------------------------------------------
    // MÉTODOS AUXILIARES
    // ---------------------------------------------

    private JLabel createSectionTitle(String title) {
        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, 20));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Serif", Font.BOLD, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createTextField(String placeholder, int height) {
        JTextField field = new JTextField(placeholder);
        field.setFont(new Font("Serif", Font.PLAIN, 14));
        field.setForeground(Color.GRAY);
        field.setBackground(new Color(220, 220, 220));
        field.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        field.setMaximumSize(new Dimension(470, height));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        return field;
    }

    private JScrollPane createTextArea(String placeholder, int height) {
        JTextArea area = new JTextArea(placeholder);
        area.setFont(new Font("Serif", Font.PLAIN, 14));
        area.setForeground(Color.GRAY);
        area.setBackground(new Color(220, 220, 220));
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(area);
        scrollPane.setPreferredSize(new Dimension(470, height));
        scrollPane.setMaximumSize(new Dimension(470, height));
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setBorder(null);

        return scrollPane;
    }

    private JComboBox<String> createComboBox(String[] items, String placeholder) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(new Font("Serif", Font.PLAIN, 14));
        comboBox.setBackground(new Color(220, 220, 220));
        comboBox.setMaximumSize(new Dimension(470, 35));
        comboBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value.equals(placeholder)) {
                    setForeground(Color.GRAY);
                } else {
                    setForeground(Color.BLACK);
                }
                return this;
            }
        });

        return comboBox;
    }

    private JButton createFooterButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        button.setPreferredSize(new Dimension(150, 45));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Recepcao());
    }
}
