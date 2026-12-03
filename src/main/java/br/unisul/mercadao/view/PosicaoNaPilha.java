package br.unisul.mercadao.view;

import br.unisul.mercadao.i18n.I18n;

final class PosicaoNaPilha {

    private PosicaoNaPilha() {
    }

    static String texto(int linha, int totalDeLinhas) {
        String numero = String.valueOf(linha + 1);
        if (linha == 0) {
            return I18n.t("historico.topo", numero);
        }
        if (linha == totalDeLinhas - 1) {
            return I18n.t("historico.base", numero);
        }
        return numero;
    }
}
