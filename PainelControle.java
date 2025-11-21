import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PainelControle extends JFrame {

    // Estrutura de dados simulada
    private List<Funcionario> funcionarios = new ArrayList<>();
    private JLabel totalFuncionariosLabel;
    private JPanel recentEmployeesPanel;
    
    // Classe interna para simular funcionário
    private static class Funcionario {
        String nome;
        String cargo;

        public Funcionario(String nome, String cargo) {
            this.nome = nome;
            this.cargo = cargo;
        }
    }

    public PainelControle() {

        setTitle("Painel de Controle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245));

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel welcomeLabel = new JLabel("Olá, Gestor", SwingConstants.LEFT);
        welcomeLabel.setFont(new Font("Serif", Font.BOLD, 24));
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(welcomeLabel);
        
        JLabel summaryLabel = new JLabel("aqui está um resumo de hoje", SwingConstants.LEFT);
        summaryLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        summaryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(summaryLabel);
        contentPanel.add(Box.createVerticalStrut(20));

        // Painel de cards
        JPanel cardPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        cardPanel.setOpaque(false);
        cardPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Card 1 — Total Funcionários
        JPanel totalCard = createSummaryCard("Total de\nFuncionários", "👥", "0", "caminho/para/icone_funcionarios.png");
        totalFuncionariosLabel = (JLabel) totalCard.getClientProperty("valueLabel");
        cardPanel.add(totalCard);
        
        // Card 2 — Cadastrar
        JPanel registerCard = createSummaryCard("Cadastrar Funcionário", "➕", "Cadastrar", "caminho/para/icone_cadastro.png");
        registerCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cadastrarFuncionario();
            }
        });
        cardPanel.add(registerCard);
        
        // Card 3 — Remover
        JPanel removeCard = createSummaryCard("Remover Funcionário", "🗑️", "Remover", "caminho/para/icone_remover.png");
        removeCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                removerFuncionario();
            }
        });
        cardPanel.add(removeCard);
        
        // Card 4 — Tabela Salarial
        JPanel salaryCard = createSummaryCard("Tabela Salarial", "💰", "Consultar", "caminho/para/icone_salario.png");
        salaryCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                consultarTabelaSalarial();
            }
        });
        cardPanel.add(salaryCard);
        
        contentPanel.add(cardPanel);
        contentPanel.add(Box.createVerticalStrut(40));

        JLabel recentLabel = new JLabel("Últimos 3 Funcionários Registrados", SwingConstants.LEFT);
        recentLabel.setFont(new Font("Serif", Font.BOLD, 18));
        recentLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(recentLabel);
        contentPanel.add(Box.createVerticalStrut(10));
        
        recentEmployeesPanel = new JPanel();
        recentEmployeesPanel.setLayout(new BoxLayout(recentEmployeesPanel, BoxLayout.Y_AXIS));
        recentEmployeesPanel.setBackground(Color.WHITE);
        recentEmployeesPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        recentEmployeesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        recentEmployeesPanel.setMaximumSize(new Dimension(700, 150));
        
        JScrollPane scrollPane = new JScrollPane(recentEmployeesPanel);
        scrollPane.setPreferredSize(new Dimension(700, 150));
        scrollPane.setMaximumSize(new Dimension(700, 150));
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        contentPanel.add(scrollPane);
        
        contentPanel.add(Box.createVerticalGlue());
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);
        
        // Dados iniciais simulados
        funcionarios.add(new Funcionario("João da Silva", "Gerente"));
        funcionarios.add(new Funcionario("Maria Souza", "Atendente"));
        funcionarios.add(new Funcionario("Pedro Santos", "Limpeza"));
        updateDashboard();
        
        setVisible(true);
    }

    // Atualiza Painel
    private void updateDashboard() {

        totalFuncionariosLabel.setText(String.valueOf(funcionarios.size()));
        
        recentEmployeesPanel.removeAll();
        
        int count = 0;
        for (int i = funcionarios.size() - 1; i >= 0 && count < 3; i--) {
            Funcionario f = funcionarios.get(i);
            JLabel label = new JLabel(String.format("%d. %s - %s", (funcionarios.size() - i), f.nome, f.cargo));
            label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            label.setAlignmentX(Component.LEFT_ALIGNMENT);
            recentEmployeesPanel.add(label);
            count++;
        }
        
        recentEmployeesPanel.revalidate();
        recentEmployeesPanel.repaint();
    }


    // ****************** CARDS ********************

    private JPanel createSummaryCard(String title, String unicodeIcon, String value, String iconPath) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(150, 150));
        card.setBackground(new Color(220, 220, 220));
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel iconLabel = new JLabel(unicodeIcon);
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 30));
        iconLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        try {
            if (iconPath != null && !iconPath.isEmpty()) {
                ImageIcon imageIcon = new ImageIcon(iconPath);
                if (imageIcon.getImageLoadStatus() == MediaTracker.COMPLETE) {
                    Image img = imageIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
                    iconLabel.setIcon(new ImageIcon(img));
                    iconLabel.setText(null);
                } else {
                    System.err.println("Aviso: Ícone não encontrado em: " + iconPath);
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar ícone: " + e.getMessage());
        }

        card.add(iconLabel);
        card.add(Box.createVerticalStrut(5));

        JLabel titleLabel = new JLabel("<html>" + title.replace("\n", "<br>") + "</html>");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 14));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(5));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel valuePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        valuePanel.setOpaque(false);
        valuePanel.add(valueLabel);
        card.add(valuePanel);

        // 🔥 Agora podemos acessar esse Label sem fazer cast errado
        card.putClientProperty("valueLabel", valueLabel);

        return card;
    }


    // ****************** AÇÕES ********************

    private void cadastrarFuncionario() {
        String nome = JOptionPane.showInputDialog(this, "Nome do novo funcionário:", "Cadastrar Funcionário", JOptionPane.PLAIN_MESSAGE);
        if (nome != null && !nome.trim().isEmpty()) {
            String cargo = JOptionPane.showInputDialog(this, "Cargo de " + nome + ":", "Cadastrar Funcionário", JOptionPane.PLAIN_MESSAGE);
            if (cargo != null && !cargo.trim().isEmpty()) {
                funcionarios.add(new Funcionario(nome, cargo));
                updateDashboard();
                JOptionPane.showMessageDialog(this, nome + " (" + cargo + ") cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void removerFuncionario() {
        String nome = JOptionPane.showInputDialog(this, "Nome do funcionário a remover:", "Remover Funcionário", JOptionPane.PLAIN_MESSAGE);
        if (nome != null && !nome.trim().isEmpty()) {
            boolean removed = funcionarios.removeIf(f -> f.nome.equalsIgnoreCase(nome.trim()));
            if (removed) {
                updateDashboard();
                JOptionPane.showMessageDialog(this, nome + " removido com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Funcionário " + nome + " não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void consultarTabelaSalarial() {
        String tabela = "Tabela Salarial (Simulação):\n\n" +
                        "Medico: 50.000\n" +
                        "Admin: 15.000\n" +
                        "Limpeza: 10.000\n" +
                        "Outros: 8.000";

        JOptionPane.showMessageDialog(this, tabela, "Tabela Salarial", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PainelControle());
    }
}
