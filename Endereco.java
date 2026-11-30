package br.edu.armazem.modelo;
import java.io.Serializable;
public class Endereco implements Serializable {
    private static final long serialVersionUID=1L; 
private String rua,cidade; 
private int numero;
    public Endereco(){
this("Rua não informada","Cidade não informada",1);
} 
public Endereco(String r,String c,int n){
if(!setRua(r)||!setCidade(c)||!setNumero(n))
throw new IllegalArgumentException("Endereço inválido.");
}
    public String getRua(){
return rua;
} public boolean setRua(String v){
if(v!=null&&!v.isBlank()){rua=v.trim();
return true;
}
return false;
}
    public String getCidade(){
return cidade;
} 
public boolean setCidade(String v){
if(v!=null&&!v.isBlank()){
cidade=v.trim();
return true;
}
return false;
}
    public int getNumero(){
return numero;
} 
public boolean setNumero(int v){if(v>0){numero=v;
return true;
}
return false;
}
    @Override public String toString(){
return rua+", nº "+numero+" - "+cidade;
}
}
