package br.unisul.mercadao.repository;

import br.unisul.mercadao.model.CompraRegistrada;
import br.unisul.mercadao.structure.Pilha;

import java.util.ArrayList;
import java.util.List;

/** Pilha das compras feitas: a mais recente fica no topo e é a primeira a ser desfeita. */
public class HistoricoCompras {

    private final Pilha<CompraRegistrada> compras = new Pilha<>();

    public void registrar(CompraRegistrada compra) {
        compras.empilhar(compra);
    }

    public CompraRegistrada ultima() {
        return compras.espiar();
    }

    public CompraRegistrada retirarUltima() {
        return compras.desempilhar();
    }

    public List<CompraRegistrada> listarDoTopoParaBase() {
        List<CompraRegistrada> lista = new ArrayList<>();
        for (CompraRegistrada compra : compras) {
            lista.add(compra);
        }
        return lista;
    }
}
