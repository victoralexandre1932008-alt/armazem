package br.edu.armazem.modelo;
import java.time.LocalDate;
public abstract class ProdutoPerecivel extends Produto {
    private static final long serialVersionUID=1L; 
private LocalDate dataValidade; private double temperaturaConservacao;
    protected ProdutoPerecivel(){super();
}
    protected ProdutoPerecivel(String n,String d,double p,double peso,int q,int min,int t,LocalDate validade,double temp){
super(n,d,p,peso,q,min,t);
if(!setDataValidade(validade)||!setTemperaturaConservacao(temp))
throw new IllegalArgumentException("Validade ou temperatura inválida.");
}
    public LocalDate getDataValidade(){
return dataValidade;
} 
public boolean setDataValidade(LocalDate v){
if(v!=null&&!v.isBefore(LocalDate.now())){dataValidade=v;
return true;
}
return false;
}
    public double getTemperaturaConservacao(){
return temperaturaConservacao;
} 
public boolean setTemperaturaConservacao(double v){
if(Double.isFinite(v)){temperaturaConservacao=v;
return true;
}
return false;
}
    public boolean isVencido(){
return dataValidade!=null&&dataValidade.isBefore(LocalDate.now());
}
    public boolean reabastecer(int qtd,LocalDate validadeNova){
if(validadeNova==null||validadeNova.isBefore(LocalDate.now()))
return false;
if(!reabastecer(qtd))
return false;
dataValidade=validadeNova;
return true;
}
}
