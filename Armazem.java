package br.edu.armazem.modelo;
import java.io.Serializable; 
import java.util.ArrayList; 
import java.util.Collections; 
import java.util.List;
public class Armazem implements GerenciavelEstoque, Serializable {
    private static final long serialVersionUID=1L; 
private String nome; 
private Endereco endereco; 
private double capacidadeMaximaKg; 
private final List<Produto> produtos=new ArrayList<>(); 
private int proximoCodigo=1;
    public Armazem(){
nome="Armazém";
endereco=new Endereco();
capacidadeMaximaKg=1000;
}
    public Armazem(String nome,Endereco endereco,double capacidade){
if(!setNome(nome)||endereco==null||!setCapacidadeMaximaKg(capacidade))
throw new IllegalArgumentException("Dados do armazém inválidos.");
this.endereco=endereco;
}
    public String getNome(){
return nome;
} 
public boolean setNome(String v){
if(v!=null&&v.trim().length()>=3){nome=v.trim();
return true;
}
return false;
}
    public Endereco getEndereco(){
return endereco;
} public void setEndereco(Endereco e){
if(e!=null)endereco=e;
else 
throw new IllegalArgumentException("Endereço obrigatório.");
}
    public double getCapacidadeMaximaKg(){
return capacidadeMaximaKg;
} 
public boolean setCapacidadeMaximaKg(double v){
if(Double.isFinite(v)&&v>0&&v>=getPesoAtualArmazenado()){
capacidadeMaximaKg=v;
return true;
}
return false;
}
    public List<Produto> getProdutos(){
return Collections.unmodifiableList(produtos);
}
    public double getPesoAtualArmazenado(){
return produtos.stream().mapToDouble(p->p.getPeso()*p.getQuantidadeEstoque()).sum();
}
    public double getEspacoDisponivelKg(){
return capacidadeMaximaKg-getPesoAtualArmazenado();
}
    @Override public void adicionarProduto(Produto p){
if(p==null)
throw new IllegalArgumentException("Produto obrigatório.");
if(getPesoAtualArmazenado()+p.getPeso()*p.getQuantidadeEstoque()>capacidadeMaximaKg)
throw new IllegalArgumentException(String.format("Capacidade excedida. Espaço disponível: %.2f kg.",getEspacoDisponivelKg()));
p.definirCodigo(proximoCodigo++);
produtos.add(p);
}
    @Override public boolean atualizarProduto(Produto p){
if(p==null)
return false;
Produto atual=buscarProduto(p.getCodigo());
if(atual==null)
return false;
double novoPeso=getPesoAtualArmazenado()-atual.getPeso()*atual.getQuantidadeEstoque()+p.getPeso()*p.getQuantidadeEstoque();
if(novoPeso>capacidadeMaximaKg)
return false;
int i=produtos.indexOf(atual);
produtos.set(i,p);
return true;
}
    public boolean reabastecerProduto(int codigo,int quantidade){
Produto p=buscarProduto(codigo);
if(p==null||quantidade<=0)
return false;
double adicional=p.getPeso()*quantidade;if(adicional>getEspacoDisponivelKg())
throw new IllegalArgumentException(String.format("Capacidade excedida. Espaço disponível: %.2f kg.",getEspacoDisponivelKg()));
return p.reabastecer(quantidade);
}
    public boolean reabastecerPerecivel(int codigo,int quantidade,java.time.LocalDate validade){
Produto p=buscarProduto(codigo);
if(!(p instanceof ProdutoPerecivel pp))
return false;
double adicional=p.getPeso()*quantidade;if(quantidade<=0||adicional>getEspacoDisponivelKg())
throw new IllegalArgumentException("Capacidade insuficiente ou quantidade inválida.");
return pp.reabastecer(quantidade,validade);
}
    @Override public boolean removerProduto(int codigo){
return produtos.removeIf(p->p.getCodigo()==codigo);
}
    @Override public Produto buscarProduto(int codigo){
return produtos.stream().filter(p->p.getCodigo()==codigo).findFirst().orElse(null);
}
    @Override public String toString(){
return nome+" - "+endereco;
}
}
