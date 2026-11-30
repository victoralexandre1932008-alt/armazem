package br.edu.armazem.modelo;
public class Cliente extends Usuario {
    private static final long serialVersionUID=1L;
    public Cliente(){super();
} 
public Cliente(String n,String e,String s){
super(n,e,s);
}
    @Override public String getTipoUsuario(){
return "Cliente";
}
}
