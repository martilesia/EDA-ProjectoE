import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    public Login() {
        // Configuração básica da janela
        setTitle("Hospital VivaBem");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 600); 
        setLocationRelativeTo(null); 

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245)); 

        JPanel imageContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        imageContainer.setPreferredSize(new Dimension(600, 200));
        imageContainer.setBackground(new Color(255, 255, 255)); 

        int imgWidth = 200;
        int imgHeight = 200;

        imageContainer.add(createImagePanel("C:\\Users\\Martilezia\\Pictures\\Screenshots\\foto1.jfif", imgWidth, imgHeight, "Corredor"));
        imageContainer.add(createImagePanel("C:\\Users\\Martilezia\\Pictures\\Screenshots\\foto2.jfif", imgWidth, imgHeight, "Recepção"));
        imageContainer.add(createImagePanel("C:\\Users\\Martilezia\\Pictures\\Screenshots\\foto3.avif", imgWidth, imgHeight, "Leitos"));

        mainPanel.add(imageContainer, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));

        JLabel welcomeLabel = new JLabel("Bem-Vindo(a) ao nosso Sistema", SwingConstants.CENTER);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setFont(new Font("Serif", Font.BOLD, 20));
        contentPanel.add(welcomeLabel);

        JLabel instructionLabel = new JLabel("Faça login para acessar o Sistema", SwingConstants.CENTER);
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        instructionLabel.setFont(new Font("Serif", Font.PLAIN, 12));
        instructionLabel.setForeground(Color.GRAY);
        contentPanel.add(instructionLabel);
        contentPanel.add(Box.createVerticalStrut(30));

        JPanel userPanel = createInputRow("Usuário:", false);
        userPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(userPanel);
        contentPanel.add(Box.createVerticalStrut(20));

        JPanel passwordPanel = createInputRow("Senha:", true);
        passwordPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(passwordPanel);
        contentPanel.add(Box.createVerticalStrut(30));

        JButton enterButton = new JButton("Entrar");
        enterButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        enterButton.setForeground(Color.WHITE);
        enterButton.setBackground(new Color(100, 150, 170));
        enterButton.setFocusPainted(false);
        enterButton.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        enterButton.setPreferredSize(new Dimension(150, 45));
        enterButton.setMaximumSize(new Dimension(150, 45));
        contentPanel.add(enterButton);
        contentPanel.add(Box.createVerticalStrut(15));

        // ---------------------------------------------------
        // ✔ EVENTO ADICIONADO SEM MEXER NO RESTO DA TELA
        // ---------------------------------------------------
        enterButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "Login realizado com sucesso!",
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
            );

            // Se quiser abrir a outra tela, basta descomentar:
            // new Recepcao(); 
            // dispose(); 
        });
        // ---------------------------------------------------

        JLabel forgotPasswordLabel = new JLabel("Esqueceu a senha?", SwingConstants.CENTER);
        forgotPasswordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        forgotPasswordLabel.setFont(new Font("Serif", Font.PLAIN, 12));
        forgotPasswordLabel.setForeground(new Color(100, 150, 170));
        contentPanel.add(forgotPasswordLabel);

        contentPanel.add(Box.createVerticalGlue()); 
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createImagePanel(String imagePath, int width, int height, String placeholderText) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(width, height));
        panel.setBackground(new Color(220, 220, 220)); 
        
        try {
            ImageIcon imageIcon = new ImageIcon(imagePath); 
            Image image = imageIcon.getImage();
            Image newimg = image.getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH); 
            imageIcon = new ImageIcon(newimg);
            JLabel imageLabel = new JLabel(imageIcon);
            panel.add(imageLabel);
        } catch (Exception e) {
            JLabel placeholder = new JLabel(placeholderText + " (Arquivo não encontrado)");
            placeholder.setFont(new Font("Serif", Font.ITALIC, 12));
            placeholder.setForeground(new Color(100, 100, 100));
            panel.add(placeholder);
        }
        return panel;
    }

    private JPanel createInputRow(String labelText, boolean isPassword) {
        JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        rowPanel.setOpaque(false);
        rowPanel.setMaximumSize(new Dimension(450, 35));
        
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Serif", Font.BOLD, 16));
        label.setPreferredSize(new Dimension(80, 30));
        rowPanel.add(label);

        JPanel fieldPanel = new JPanel(new BorderLayout());
        fieldPanel.setBackground(new Color(220, 220, 220));
        fieldPanel.setPreferredSize(new Dimension(300, 30));
        fieldPanel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));

        if (isPassword) {
            JPasswordField passwordField = new JPasswordField();
            passwordField.setBorder(null);
            passwordField.setBackground(new Color(220, 220, 220));
            fieldPanel.add(passwordField, BorderLayout.CENTER);
            
            JLabel iconLabel = new JLabel("Ø");
            iconLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
            iconLabel.setForeground(Color.GRAY);
            fieldPanel.add(iconLabel, BorderLayout.EAST);
            
        } else {
            JTextField textField = new JTextField();
            textField.setBorder(null);
            textField.setBackground(new Color(220, 220, 220));
            fieldPanel.add(textField, BorderLayout.CENTER);
        }
        
        rowPanel.add(fieldPanel);
        return rowPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Login();
        });
    }
}
