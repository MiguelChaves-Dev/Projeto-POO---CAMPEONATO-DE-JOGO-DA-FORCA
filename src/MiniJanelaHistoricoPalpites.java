import Exceptions.CamposVaziosException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MiniJanelaHistoricoPalpites extends LayoutJanela {
    private Jogador jogador;
    private Partida partida;
    private Persistencia persistencia = new Persistencia();
    private CentralDeInformacoes central = persistencia.recuperarCentral();

    public MiniJanelaHistoricoPalpites(Partida p, Jogador j) {
        super("Campeonato de Forca - Histórico de Palpites", 600, 450);
        this.partida = p;
        try {
            Jogador jogadorAtual = central.recuperarJogadorPorEmail(j.getEmail());
            if (jogadorAtual != null) {
                jogador = jogadorAtual;
            } else {
                jogador = j;
            }
        } catch (CamposVaziosException e) {
            // Não Acontece Nada
        }
        criarTexto();
        criarBotao();
        setVisible(true);
    }

    private void criarTexto() {
        Color roxo = new Color(110, 70, 200);

        JLabel lblTitulo = new JLabel("HISTÓRICO DE PALPITES", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
        lblTitulo.setBounds(0, 10, 600, 60);
        lblTitulo.setForeground(roxo);
        add(lblTitulo);

        JTextArea areaPalpites = new JTextArea();
        areaPalpites.setFont(new Font("Comic Sans MS", Font.PLAIN, 15));
        areaPalpites.setEditable(false);
        areaPalpites.setLineWrap(true);
        areaPalpites.setWrapStyleWord(true);
        areaPalpites.setMargin(new Insets(10, 10, 10, 10));

        StringBuilder sb = new StringBuilder();
        List<?> palpites = partida.getLogsOperacoes(); // <-- Ajuste aqui se o getter na classe Partida tiver outro nome

        if (palpites == null || palpites.isEmpty()) {
            sb.append("Nenhum palpite registrado nesta partida.");
        } else {
            int turno = 1;
            for (Object item : palpites) {
                sb.append(turno).append("º Palpite: ").append(item.toString()).append("\n");
                turno++;
            }
        }
        areaPalpites.setText(sb.toString());

        JScrollPane scroll = new JScrollPane(areaPalpites);
        scroll.setBounds(50, 80, 500, 290);
        scroll.setBorder(BorderFactory.createLineBorder(roxo, 2));
        add(scroll);
    }

    private void criarBotao() {
        JButton btVoltar = new JButton("Voltar");
        btVoltar.setBounds(10, 405, 80, 30);
        btVoltar.setFont(new Font("Comic Sans MS", Font.BOLD, 13));
        btVoltar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new JanelaEstatisticasJogador(jogador);
            }
        });
        add(btVoltar);
    }
}