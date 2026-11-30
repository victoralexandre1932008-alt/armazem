package br.edu.armazem.modelo;
public interface GerenciavelEstoque {
    void adicionarProduto(Produto produto);
    boolean atualizarProduto(Produto produto);
    boolean removerProduto(int codigo);
    Produto buscarProduto(int codigo);
}
