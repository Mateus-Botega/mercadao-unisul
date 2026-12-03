package br.unisul.mercadao.view;

import br.unisul.mercadao.i18n.I18n;

public enum OpcaoConflitoRestauracao {
    RESTAURAR_COM_OUTRO_NOME("conflito.renomear", "dica.conflito_renomear", Icones.EDITAR),
    DESCARTAR_DA_PILHA("conflito.descartar", "dica.conflito_descartar", Icones.REMOVER),
    CANCELAR(null, null, null);

    private final String chaveTitulo;
    private final String chaveDica;
    private final String nomeIcone;

    OpcaoConflitoRestauracao(String chaveTitulo, String chaveDica, String nomeIcone) {
        this.chaveTitulo = chaveTitulo;
        this.chaveDica = chaveDica;
        this.nomeIcone = nomeIcone;
    }

    String getTitulo() {
        return I18n.t(chaveTitulo);
    }

    String getDica() {
        return I18n.t(chaveDica);
    }

    String getNomeIcone() {
        return nomeIcone;
    }
}
