package br.edu.armazem.modelo;
import java.time.LocalDate;
public class Bebida extends ProdutoPerecivel implements Fragil {
    private static final long serialVersionUID=1L; 
private boolean alcoolica; 
private double volumeMl;
    public Bebida(){super();
}
    public Bebida(String n,String d,double p,double peso,int q,int min,int t,LocalDate validade,double temp,double volume,boolean alcoolica){
super(n,d,p,peso,q,min,t,validade,temp);
if(!setVolumeMl(volume))
throw new IllegalArgumentException("Volume deve ser maior que zero.");
this.alcoolica=alcoolica;
}
    public double getVolumeMl(){
return volumeMl;
} 
public boolean setVolumeMl(double v){
if(Double.isFinite(v)&&v>0){volumeMl=v;
return true;
}
return false;
}
    public boolean isAlcoolica(){
return alcoolica;
} 
public void setAlcoolica(boolean v){
alcoolica=v;
}
    @Override public double calcularTaxaManuseio(){
return getPrecoUnitario()*0.03;
}
    @Override public double getTaxaEmbalagemEspecial(){return 4.0;} @Override public String getInstrucoesManuseio(){return "Manter na posição vertical e evitar impactos.";}
    @Override public String exibirDetalhes(){
return String.format("Volume: %.0f ml | Alcoólica: %s | Validade: %s",volumeMl,alcoolica?"Sim":"Não",getDataValidade());
}
}
