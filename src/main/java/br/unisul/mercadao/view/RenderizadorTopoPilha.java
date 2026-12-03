package br.unisul.mercadao.view;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

final class RenderizadorTopoPilha extends DefaultTableCellRenderer {

    private static final long serialVersionUID = 1L;
    private static final int LINHA_DO_TOPO = 0;
    private static final Color FUNDO_DO_TOPO = new Color(255, 236, 179);

    @Override
    public Component getTableCellRendererComponent(JTable tabela, Object valor, boolean selecionada,
                                                   boolean comFoco, int linha, int coluna) {
        super.getTableCellRendererComponent(tabela, valor, selecionada, comFoco, linha, coluna);
        boolean topo = linha == LINHA_DO_TOPO;
        setFont(topo ? tabela.getFont().deriveFont(Font.BOLD) : tabela.getFont());
        if (!selecionada) {
            setBackground(topo ? FUNDO_DO_TOPO : tabela.getBackground());
            setForeground(tabela.getForeground());
        }
        return this;
    }
}
