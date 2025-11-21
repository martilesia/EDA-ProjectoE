import javax.swing.*;
import java.awt.*;

public class PainelChamada extends JFrame {

    public PainelChamada() {
        setTitle("Painel De Chamada");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Pacientes  em Atendimento", SwingConstants.CENTER);
        titulo.setFont(new Font("Serif", Font.BOLD, 24));
        add(titulo, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 10, 10));
        grid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        grid.add(criarPainel("! Emergência", "E35", "Sala de Emergência 1", Color.RED));
        grid.add(criarPainel("! Urgência", "U31", "Sala de Urgência 5", Color.GREEN));
        grid.add(criarPainel("! Urgência", "U30", "Sala de Urgência 4", Color.GREEN));
        grid.add(criarPainel("Normal", "N102", "Consultoria 6", Color.BLUE));

        add(grid, BorderLayout.CENTER);
    }

    private JPanel criarPainel(String titulo, String senha, String local, Color corFundo) {
        JPanel painel = new JPanel();
        painel.setBackground(corFundo);
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 26));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSenha = new JLabel("Senha", SwingConstants.CENTER);
        lblSenha.setFont(new Font("Serif", Font.PLAIN, 20));
        lblSenha.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valorSenha = new JLabel(senha, SwingConstants.CENTER);
        valorSenha.setFont(new Font("Serif", Font.BOLD, 26));
        valorSenha.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblLocal = new JLabel("Local", SwingConstants.CENTER);
        lblLocal.setFont(new Font("Serif", Font.PLAIN, 20));
        lblLocal.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valorLocal = new JLabel(local, SwingConstants.CENTER);
        valorLocal.setFont(new Font("Serif", Font.BOLD, 22));
        valorLocal.setAlignmentX(Component.CENTER_ALIGNMENT);

        painel.add(Box.createVerticalGlue());
        painel.add(lblTitulo);
        painel.add(Box.createVerticalStrut(15));
        painel.add(lblSenha);
        painel.add(valorSenha);
        painel.add(Box.createVerticalStrut(15));
        painel.add(lblLocal);
        painel.add(valorLocal);
        painel.add(Box.createVerticalGlue());

        return painel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PainelChamada().setVisible(true);
        });
    }
}

