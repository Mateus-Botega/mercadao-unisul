package br.unisul.mercadao.view;

import br.unisul.mercadao.i18n.I18n;
import br.unisul.mercadao.model.Produto;

import javax.swing.table.AbstractTableModel;
import java.util.List;

final class ProdutoRemovidoTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    static final int COLUNA_POSICAO = 0;
    static final int COLUNA_CODIGO = 1;
    static final int COLUNA_NOME = 2;
    static final int COLUNA_SECAO = 3;
    private static final int TOTAL_COLUNAS = 4;

    private final transient List<Produto> produtos;

    ProdutoRemovidoTableModel(List<Produto> produtos) {
        this.produtos = produtos;
    }

    @Override
    public int getRowCount() {
        return produtos.size();
    }

    @Override
    public int getColumnCount() {
        return TOTAL_COLUNAS;
    }

    @Override
    public String getColumnName(int coluna) {
        String chave = switch (coluna) {
            case COLUNA_POSICAO -> "coluna.posicao";
            case COLUNA_CODIGO -> "coluna.codigo";
            case COLUNA_NOME -> "coluna.nome";
            default -> "coluna.secao";
        };
        return I18n.t(chave);
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Produto produto = produtos.get(linha);
        return switch (coluna) {
            case COLUNA_POSICAO -> PosicaoNaPilha.texto(linha, produtos.size());
            case COLUNA_CODIGO -> String.valueOf(produto.getId());
            case COLUNA_NOME -> produto.getNome();
            default -> produto.getSecao();
        };
    }
}
