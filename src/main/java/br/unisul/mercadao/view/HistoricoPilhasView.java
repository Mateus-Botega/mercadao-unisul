package br.unisul.mercadao.view;

import br.unisul.mercadao.i18n.I18n;
import br.unisul.mercadao.model.HistoricoPilhas;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.TableModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public final class HistoricoPilhasView extends JPanel {

    private static final long serialVersionUID = 1L;
    private static final int ALTURA_DA_LINHA = 26;
    private static final int COLUNA_POSICAO = 0;
    private static final int LARGURA_COLUNA_POSICAO = 80;
    private static final int LARGURA_COLUNA_NOME = 200;
    private static final int LARGURA_OUTRAS_COLUNAS = 80;
    private static final int ESPACO_ENTRE_PILHAS = 16;
    private static final Dimension TAMANHO_DE_CADA_PILHA = new Dimension(540, 280);

    private HistoricoPilhasView(HistoricoPilhas historico) {
        super(new BorderLayout(0, 10));
        JPanel pilhas = new JPanel(new GridLayout(1, 2, ESPACO_ENTRE_PILHAS, 0));
        pilhas.add(criarSecao("historico.compras", new CompraRegistradaTableModel(historico.compras()),
                CompraRegistradaTableModel.COLUNA_PRODUTO));
        pilhas.add(criarSecao("historico.removidos", new ProdutoRemovidoTableModel(historico.removidos()),
                ProdutoRemovidoTableModel.COLUNA_NOME));
        add(pilhas, BorderLayout.CENTER);
        add(criarRodape(), BorderLayout.SOUTH);
    }

    public static void exibir(HistoricoPilhas historico) {
        HistoricoPilhasView tela = new HistoricoPilhasView(historico);
        String titulo = I18n.t("historico.titulo");
        String textoBotao = I18n.t("botao.fechar");
        Icon icone = Icones.dialogo(Icones.HISTORICO);
        Dialogos.abrirComBotao(titulo, tela, textoBotao, icone);
    }

    private static JPanel criarSecao(String chaveTitulo, TableModel modelo, int colunaNome) {
        JLabel titulo = new JLabel(I18n.t(chaveTitulo));
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD));
        JComponent conteudo = modelo.getRowCount() == 0 ? criarAvisoPilhaVazia() : criarTabela(modelo, colunaNome);
        conteudo.setPreferredSize(TAMANHO_DE_CADA_PILHA);
        JPanel secao = new JPanel(new BorderLayout(0, 6));
        secao.add(titulo, BorderLayout.NORTH);
        secao.add(conteudo, BorderLayout.CENTER);
        return secao;
    }

    private static JComponent criarTabela(TableModel modelo, int colunaNome) {
        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(ALTURA_DA_LINHA);
        tabela.setFillsViewportHeight(true);
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.setDefaultRenderer(Object.class, new RenderizadorTopoPilha());
        for (int coluna = 0; coluna < modelo.getColumnCount(); coluna++) {
            int largura = larguraDaColuna(coluna, colunaNome);
            tabela.getColumnModel().getColumn(coluna).setPreferredWidth(largura);
        }
        return new JScrollPane(tabela);
    }

    private static int larguraDaColuna(int coluna, int colunaNome) {
        if (coluna == COLUNA_POSICAO) {
            return LARGURA_COLUNA_POSICAO;
        }
        return coluna == colunaNome ? LARGURA_COLUNA_NOME : LARGURA_OUTRAS_COLUNAS;
    }

    private static JComponent criarAvisoPilhaVazia() {
        JLabel aviso = new JLabel(I18n.t("historico.vazia"), SwingConstants.CENTER);
        aviso.setBorder(BorderFactory.createEtchedBorder());
        return aviso;
    }

    private static JLabel criarRodape() {
        JLabel rodape = new JLabel(I18n.t("historico.rodape"));
        rodape.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
        return rodape;
    }
}
