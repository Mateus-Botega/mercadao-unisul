package br.unisul.mercadao.view;

import br.unisul.mercadao.i18n.I18n;

import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public final class ConflitoRestauracaoView {

    private static final int ESPACO_ENTRE_BOTOES = 8;
    private static final int COLUNAS_DO_CAMPO = 30;

    private ConflitoRestauracaoView() {
    }

    public static OpcaoConflitoRestauracao escolher(String nomeDoProduto) {
        JLabel mensagem = new JLabel(I18n.t("conflito.mensagem", nomeDoProduto));
        JPanel botoes = new JPanel(new GridLayout(1, 2, ESPACO_ENTRE_BOTOES, 0));
        botoes.add(criarBotao(OpcaoConflitoRestauracao.RESTAURAR_COM_OUTRO_NOME));
        botoes.add(criarBotao(OpcaoConflitoRestauracao.DESCARTAR_DA_PILHA));
        JPanel painel = new JPanel(new BorderLayout(0, 12));
        painel.add(mensagem, BorderLayout.NORTH);
        painel.add(botoes, BorderLayout.CENTER);
        String titulo = I18n.t("conflito.titulo");
        String textoCancelar = I18n.t("botao.cancelar");
        Icon icone = Icones.dialogo(Icones.AVISO);
        Object valor = Dialogos.abrirComBotao(titulo, painel, textoCancelar, icone);
        return valor instanceof OpcaoConflitoRestauracao opcao ? opcao : OpcaoConflitoRestauracao.CANCELAR;
    }

    public static String pedirNovoNome(String sugestao) {
        JTextField campo = new JTextField(sugestao, COLUNAS_DO_CAMPO);
        campo.selectAll();
        JPanel painel = new JPanel(new BorderLayout(0, 6));
        painel.add(new JLabel(I18n.t("conflito.novo_nome")), BorderLayout.NORTH);
        painel.add(campo, BorderLayout.CENTER);
        String titulo = I18n.t("conflito.titulo");
        Icon icone = Icones.dialogo(Icones.EDITAR);
        Object valor = Dialogos.abrir(titulo, painel, JOptionPane.OK_CANCEL_OPTION, icone, campo);
        return Dialogos.foiConfirmado(valor) ? campo.getText() : null;
    }

    private static JButton criarBotao(OpcaoConflitoRestauracao opcao) {
        return Componentes.botaoDeMenu(opcao.getTitulo(), opcao.getDica(), opcao.getNomeIcone(), opcao);
    }
}
