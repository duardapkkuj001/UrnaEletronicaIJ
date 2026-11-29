package urna;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TelaSobre extends JFrame {

    private JLabel lbTitulo, lbAutor, lbTurma, lbEscola, lbProfessor, lbData;
    private JPanel painelTitulo, painelDados, painelRodape;
    private JButton btFechar;

    public TelaSobre() {
        setLayout(new BorderLayout());

        // Criação dos componentes (troque os textos pelos SEUS dados)
        lbTitulo = new JLabel("Urna Eletrônica - Simulador", JLabel.CENTER);
        lbTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lbTitulo.setForeground(Color.WHITE);

        lbAutor = new JLabel("Desenvolvido por: Maria Eduarda Soares, Ana Karla Cardoso Lemos,Isabela Duarte Rodrigues");
        lbTurma = new JLabel("Turma: 2º ano - Curso Técnico em Informática para Internet");
        lbEscola = new JLabel("Instituição: Instituto Federal de Educação, Ciência e Tecnologia do Estado do Ceará");
        lbProfessor = new JLabel("Professor(a): Vitor Adler Reis Paiva");
        lbData = new JLabel("Data: 04/12/2026");
        btFechar = new JButton("Fechar");

        // Montagem dos painéis
        painelTitulo = new JPanel(new FlowLayout());
        painelTitulo.setBackground(new Color(0, 90, 60));
        painelTitulo.add(lbTitulo);

        painelDados = new JPanel(new GridLayout(0, 1, 5, 5));
        painelDados.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        painelDados.add(lbAutor);
        painelDados.add(lbTurma);
        painelDados.add(lbEscola);
        painelDados.add(lbProfessor);
        painelDados.add(lbData);

        painelRodape = new JPanel(new FlowLayout());
        painelRodape.add(btFechar);

        // Adicionando os painéis à tela
        add(painelTitulo, BorderLayout.NORTH);
        add(painelDados, BorderLayout.CENTER);
        add(painelRodape, BorderLayout.SOUTH);

        // Evento do botão: dispose() fecha SÓ esta janela
        btFechar.addActionListener(e -> dispose());

        setTitle("Sobre");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 320);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
