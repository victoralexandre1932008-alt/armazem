package br.edu.armazem.modelo;
import java.io.Serializable;
public abstract class Produto implements Serializable {
    private static final long serialVersionUID=1L; 
private int codigo; 
private String nome,descricao; 
private double precoUnitario,peso; 
private int quantidadeEstoque,estoqueMinimo,tempoSeparacaoMinutos;
    protected Produto(){ }
    protected Produto(String n,String d,double preco,double peso,int qtd,int minimo,int tempo){
if(!setNome(n)||!setDescricao(d)||!setPrecoUnitario(preco)||!setPeso(peso)||!setQuantidadeEstoque(qtd)||!setEstoqueMinimo(minimo)||!setTempoSeparacaoMinutos(tempo))
throw new IllegalArgumentException("Dados do produto inválidos (RN01).");
}
    public abstract double calcularTaxaManuseio(); 
public abstract String exibirDetalhes();
    public int getCodigo(){
return codigo;
} 
public void definirCodigo(int c){
if(c<=0)
throw new IllegalArgumentException("Código inválido.");
codigo=c;
}
    public String getNome(){
return nome;
} 
public boolean setNome(String v){
if(v!=null&&v.trim().length()>=3){
nome=v.trim();
return true;
}
return false;
}
    public String getDescricao(){
return descricao;
} 
public boolean setDescricao(String v){
if(v!=null&&!v.isBlank()){
descricao=v.trim();
return true;
}
return false;
}
    public double getPrecoUnitario(){
return precoUnitario;
} 
public boolean setPrecoUnitario(double v){
if(Double.isFinite(v)&&v>0){
precoUnitario=v;
return true;
}
return false;
}
    public double getPeso(){
return peso;
} 
public boolean setPeso(double v){
if(Double.isFinite(v)&&v>0){peso=v;
return true;
}
return false;
}
    public int getQuantidadeEstoque(){
return quantidadeEstoque;
} 
public boolean setQuantidadeEstoque(int v){
if(v>=0){quantidadeEstoque=v;
return true;
}
return false;
}
    public int getEstoqueMinimo(){
return estoqueMinimo;
}
 public boolean setEstoqueMinimo(int v){
if(v>=0){estoqueMinimo=v;
return true;
}
return false;
}
    public int getTempoSeparacaoMinutos(){
return tempoSeparacaoMinutos;
} 
public boolean setTempoSeparacaoMinutos(int v){
if(v>0){tempoSeparacaoMinutos=v;
return true;
}
return false;
}
    public boolean reabastecer(int qtd){
if(qtd<=0||quantidadeEstoque>Integer.MAX_VALUE-qtd)
return false;
quantidadeEstoque+=qtd;
return true;
}
    public boolean isEstoqueBaixo(){
return quantidadeEstoque<=estoqueMinimo;
}
    public boolean reduzirEstoque(int qtd){
if(qtd<=0||qtd>quantidadeEstoque)
return false;
quantidadeEstoque-=qtd;
return true;
}
    @Override public String toString(){
return String.format("%d - %s | R$ %.2f | estoque: %d",codigo,nome,precoUnitario,quantidadeEstoque);
}
}
