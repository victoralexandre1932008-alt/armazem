package br.edu.armazem.modelo;
import java.io.Serializable;
public abstract class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nome, email, senha;
    protected Usuario() { }
    protected Usuario(String nome, String email, String senha) {
        if (!setNome(nome) || !setEmail(email) || !setSenha(senha)) 
throw new IllegalArgumentException("Nome, e-mail ou senha inválidos.");
    }
    public String getNome(){
return nome;
} 
public boolean setNome(String v){if(v!=null&&v.trim().length()>=3){
nome=v.trim();
return true;
}
return false;
}
    public String getEmail(){
return email;
} 
public boolean setEmail(String v){
if(v!=null&&v.contains("@")){email=v.trim();
return true;
}
return false;
}
    public String getSenha(){
return senha;
} 
public boolean setSenha(String v){
if(v!=null&&v.trim().length()>=6){senha=v;
return true;
}
return false;
}
    public abstract String getTipoUsuario();
}
