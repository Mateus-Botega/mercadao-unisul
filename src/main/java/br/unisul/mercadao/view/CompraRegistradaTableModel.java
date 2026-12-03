package br.unisul.mercadao.view;

import br.unisul.mercadao.i18n.I18n;
import br.unisul.mercadao.model.CompraRegistrada;
import br.unisul.mercadao.util.Formatador;

import javax.swing.table.AbstractTableModel;
import java.util.List;

final class CompraRegistradaTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    static final int COLUNA_POSICAO = 0;
    static final int COLUNA_PRODUTO = 1;
    static final int COLUNA_QUANTIDADE = 2;
    static final int COLUNA_PRECO_PAGO = 3;
    static final int COLUNA_TOTAL = 4;
    private static final int TOTAL_COLUNAS = 5;

    private final transient List<CompraRegistrada> compras;

    CompraRegistradaTableModel(List<CompraRegistrada> compras) {
        this.compras = compras;
    }

    @Override
    public int getRowCount() {
        return compras.size();
    }

    @Override
    public int getColumnCount() {
        return TOTAL_COLUNAS;
    }

    @Override
    public String getColumnName(int coluna) {
        String chave = switch (coluna) {
            case COLUNA_POSICAO -> "coluna.posicao";
            case COLUNA_PRODUTO -> "coluna.nome";
            case COLUNA_QUANTIDADE -> "coluna.quantidade";
            case COLUNA_PRECO_PAGO -> "coluna.preco_pago";
            default -> "coluna.total";
        };
        return I18n.t(chave);
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        CompraRegistrada compra = compras.get(linha);
        return switch (coluna) {
            case COLUNA_POSICAO -> PosicaoNaPilha.texto(linha, compras.size());
            case COLUNA_PRODUTO -> compra.produto().getNome();
            case COLUNA_QUANTIDADE -> Formatador.quantidade(compra.quantidade());
            case COLUNA_PRECO_PAGO -> Formatador.moeda(compra.precoPago());
            default -> Formatador.moeda(compra.valorPago());
        };
    }
}
