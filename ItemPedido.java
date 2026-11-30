package br.edu.armazem.modelo;
import java.io.Serializable;
public class ItemPedido implements Serializable {
    private static final long serialVersionUID=1L; 
private final Produto produto; 
private int quantidade;
    public ItemPedido(Produto p,int q){
if(p==null||q<=0||q>p.getQuantidadeEstoque())
throw new IllegalArgumentException("Produto ou quantidade inválida/sem estoque.");
produto=p;
quantidade=q;
}
    public Produto getProduto(){
return produto;
}
 public int getQuantidade(){
return quantidade;
}
    public boolean setQuantidade(int q){
if(q>0&&q<=produto.getQuantidadeEstoque()){
quantidade=q;
return true;
}
return false;
}
    public void adicionarQuantidade(int q){
if(q<=0||quantidade+q>produto.getQuantidadeEstoque())
throw new IllegalArgumentException("Quantidade maior que o estoque disponível.");
quantidade+=q;
}
    public double getValorItem(){
double embalagem=produto instanceof Fragil f?f.getTaxaEmbalagemEspecial():0;
return (produto.getPrecoUnitario()+produto.calcularTaxaManuseio()+embalagem)*quantidade;
}
    public int getTempoSeparacaoTotalMinutos(){
return produto.getTempoSeparacaoMinutos()*quantidade;
}
}
