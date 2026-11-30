package br.edu.armazem.modelo;
import java.io.Serializable; 
import java.util.ArrayList; 
import java.util.Collections; 
import java.util.List;
public class Pedido implements Serializable {
    private static final long serialVersionUID=1L; 
private static int contadorId=1; 
private final int id; 
private final Cliente cliente; 
private final Armazem armazem; 
private final List<ItemPedido> itens=new ArrayList<>(); 
private String status="ABERTO";

    public Pedido(Cliente c,Armazem a){
if(c==null||a==null)
throw new IllegalArgumentException("Cliente e armazém são obrigatórios.");
cliente=c;
armazem=a;
id=contadorId++;
}
    private void exigirAberto(){
if(!"ABERTO".equals(status))
throw new IllegalStateException("Pedido já finalizado e não pode ser alterado.");
}
    public void adicionarItem(Produto p,int qtd){
exigirAberto();
if(p==null||armazem.buscarProduto(p.getCodigo())==null)
throw new IllegalArgumentException("Produto não pertence ao armazém selecionado.");
ItemPedido existente=itens.stream().filter(i->i.getProduto().getCodigo()==p.getCodigo()).findFirst().orElse(null);
if(existente==null)itens.add(new ItemPedido(p,qtd));
else existente.adicionarQuantidade(qtd);
}
    public boolean removerItem(int codigo){
exigirAberto();
return itens.removeIf(i->i.getProduto().getCodigo()==codigo);
}
    public double getValorTotal(){
return itens.stream().mapToDouble(ItemPedido::getValorItem).sum();
}
    public int getTempoEsperaTotalMinutos(){
return itens.stream().mapToInt(ItemPedido::getTempoSeparacaoTotalMinutos).sum();
}
    public void finalizar(){
exigirAberto();
if(itens.isEmpty())
throw new IllegalStateException("Adicione pelo menos um item antes de finalizar.");
for(ItemPedido i:itens)
if(i.getQuantidade()>i.getProduto().getQuantidadeEstoque())
throw new IllegalStateException("Estoque insuficiente para: "+i.getProduto().getNome());
for(ItemPedido i:itens)i.getProduto().reduzirEstoque(i.getQuantidade());
status="FINALIZADO";
}
    public int getId(){
return id;
} 
public Cliente getCliente(){
return cliente;
} 
public Armazem getArmazem(){
return armazem;
} 
public List<ItemPedido> getItens(){
return Collections.unmodifiableList(itens);
} 
public String getStatus(){
return status;
}
}
