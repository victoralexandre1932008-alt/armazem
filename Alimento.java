package br.edu.armazem.modelo;
import java.time.LocalDate;
public class Alimento extends ProdutoPerecivel {
    private static final long serialVersionUID=1L; 
    private String categoria;
    private boolean organico;
    public Alimento(){super();}
    public Alimento(String n,String d,double p,double peso,int q,int min,int t,LocalDate validade,double temp,String categoria,boolean organico){
    super(n,d,p,peso,q,min,t,validade,temp);
    if(!setCategoria(categoria))
    throw new IllegalArgumentException("Categoria inválida.");this.organico=organico;}
    public String getCategoria(){
    return categoria;
    } 
    public boolean setCategoria(String v){
    if(v!=null&&v.trim().length()>=3){
    categoria=v.trim();
    return true;
    }
    return false;
    }
    public boolean isOrganico(){
    return organico;
    } 
    public void setOrganico(boolean v){
    organico=v;
    }
    @Override public double calcularTaxaManuseio(){
    return getPrecoUnitario()*0.02;
    }
    @Override public String exibirDetalhes(){
    return String.format("Categoria: %s | Orgânico: %s | Validade: %s | Conservação: %.1f°C",categoria,organico?"Sim":"Não",getDataValidade(),getTemperaturaConservacao());
    }
    }
