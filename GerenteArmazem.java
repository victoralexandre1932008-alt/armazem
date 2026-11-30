package br.edu.armazem.modelo;
public class GerenteArmazem extends Usuario {
    private static final long serialVersionUID=1L; 
private Armazem armazemGerenciado;
    public GerenteArmazem(){
super();
} 
public GerenteArmazem(String n,String e,String s){super(n,e,s);
}
    public Armazem getArmazemGerenciado(){
return armazemGerenciado;
} 
public void setArmazemGerenciado(Armazem a){
armazemGerenciado=a;
}
    @Override public String getTipoUsuario(){
return "Gerente do Armazém";
}
}
