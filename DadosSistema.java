package br.edu.armazem.modelo;
import java.io.*; 
import java.util.ArrayList; 
import java.util.List;
public class DadosSistema implements Serializable {
    private static final long serialVersionUID=1L; 
private final List<Usuario> usuarios=new ArrayList<>(); 
private final List<Armazem> armazens=new ArrayList<>(); 
private final List<Pedido> pedidos=new ArrayList<>();
    public List<Usuario> getUsuarios(){
return usuarios;
} 
public List<Armazem> getArmazens(){
return armazens;
} 
public List<Pedido> getPedidos(){
return pedidos;
}
    public void salvar(String caminho)
throws IOException{
try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(caminho))){out.writeObject(this);
}
}
    public static DadosSistema carregar(String caminho)
throws IOException,ClassNotFoundException{
File f=new File(caminho);
if(!f.exists())
return new DadosSistema();
try(ObjectInputStream in=new ObjectInputStream(new FileInputStream(f))){
return (DadosSistema)in.readObject();
}
}
}
