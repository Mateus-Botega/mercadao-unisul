package br.unisul.mercadao.model;

import java.util.List;

public record HistoricoPilhas(List<CompraRegistrada> compras, List<Produto> removidos) {
}
