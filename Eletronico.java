package br.edu.armazem.modelo;
public class Eletronico extends Produto implements Fragil {
    private static final long serialVersionUID=1L; 
private int voltagem,garantiaMeses;
    public Eletronico(){super();
}
    public Eletronico(String n,String d,double p,double peso,int q,int min,int t,int voltagem,int garantia){
super(n,d,p,peso,q,min,t);
if(!setVoltagem(voltagem)||!setGarantiaMeses(garantia))
throw new IllegalArgumentException("Voltagem deve ser 110/220 e garantia entre 0 e 60 meses.");
}
    public int getVoltagem(){
return voltagem;
} 
public boolean setVoltagem(int v){
if(v==110||v==220){voltagem=v;
return true;
}
return false;
}
    public int getGarantiaMeses(){
return garantiaMeses;
} 
public boolean setGarantiaMeses(int v){
if(v>=0&&v<=60){garantiaMeses=v;
return true;
}
return false;
}
    @Override public double calcularTaxaManuseio(){
return getPrecoUnitario()*0.05;
}
    @Override public double getTaxaEmbalagemEspecial(){
return 4.0;
} 
@Override public String getInstrucoesManuseio(){
return "Transportar com cuidado, sem quedas ou umidade.";
}
    @Override public String exibirDetalhes(){
return String.format("Voltagem: %d V | Garantia: %d meses",voltagem,garantiaMeses);
}
}
