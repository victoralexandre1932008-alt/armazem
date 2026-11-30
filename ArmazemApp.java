package br.edu.armazem;

import br.edu.armazem.modelo.*;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.Optional;

/** Interface JavaFX; as regras e entidades permanecem no pacote modelo, sem dependência de JavaFX. */
public class ArmazemApp extends Application {
    private static final String ARQUIVO="dados_armazem.dat";
    private DadosSistema dados;
    private Stage janela;
    private Armazem armazemAtual;
    private Pedido pedidoAtual;

    @Override public void start(Stage stage) {
        janela=stage;
        try { dados=DadosSistema.carregar(ARQUIVO); }
        catch(Exception e){dados=new DadosSistema();alerta(Alert.AlertType.WARNING,"Dados","Não foi possível carregar os dados: "+e.getMessage());}
        telaLogin(); janela.setTitle("Sistema de Gestão de Armazém"); janela.show();
    }

    private void telaLogin(){
        TextField nome=new TextField(); nome.setPromptText("Nome (mínimo 3 caracteres)");
        TextField email=new TextField(); email.setPromptText("E-mail"); PasswordField senha=new PasswordField(); senha.setPromptText("Senha (mínimo 6 caracteres)");
        ComboBox<String> perfil=new ComboBox<>(FXCollections.observableArrayList("Gerente do Armazém","Cliente")); perfil.setValue("Cliente");
        Button entrar=new Button("Entrar / Cadastrar");
        entrar.setOnAction(e->{try{
            Usuario u=perfil.getValue().equals("Cliente")?new Cliente(nome.getText(),email.getText(),senha.getText()):new GerenteArmazem(nome.getText(),email.getText(),senha.getText());
            dados.getUsuarios().removeIf(x->x.getEmail().equalsIgnoreCase(u.getEmail()));dados.getUsuarios().add(u);salvar();
            if(u instanceof GerenteArmazem g)telaGerente(g);else telaCliente((Cliente)u);
        }catch(Exception ex){erro(ex.getMessage());}});
        VBox box=new VBox(10,new Label("LOGIN E CADASTRO"),nome,email,senha,perfil,entrar);box.setPadding(new Insets(20));
        janela.setScene(new Scene(box,420,300));
    }

    private void telaGerente(GerenteArmazem gerente){
        TextField nomeArm=new TextField();nomeArm.setPromptText("Nome do armazém");TextField rua=new TextField();rua.setPromptText("Rua");TextField numero=new TextField();numero.setPromptText("Número");TextField cidade=new TextField();cidade.setPromptText("Cidade");TextField capacidade=new TextField();capacidade.setPromptText("Capacidade máxima (kg)");
        Button criarArm=new Button("Cadastrar armazém"); Label espaco=new Label();
        criarArm.setOnAction(e->{try{Armazem a=new Armazem(nomeArm.getText(),new Endereco(rua.getText(),cidade.getText(),Integer.parseInt(numero.getText())),Double.parseDouble(capacidade.getText()));dados.getArmazens().add(a);gerente.setArmazemGerenciado(a);armazemAtual=a;salvar();espaco.setText("Armazém cadastrado: "+a); }catch(Exception ex){erro(ex.getMessage());}});

        ComboBox<String> tipo=new ComboBox<>(FXCollections.observableArrayList("Alimento","Bebida","Eletrônico"));tipo.setValue("Alimento");
        TextField pn=campo("Nome do produto"),desc=campo("Descrição"),preco=campo("Preço unitário (R$)"),peso=campo("Peso (kg)"),qtd=campo("Quantidade"),min=campo("Estoque mínimo"),tempo=campo("Tempo separação (min/un.)"),extra1=campo("Categoria / volume ml / voltagem"),extra2=campo("Temperatura °C / garantia meses"),extra3=campo("Alimento: orgânico? true/false | Bebida: alcoólica? true/false");
        DatePicker validade=new DatePicker(LocalDate.now().plusDays(30));Button cadastrar=new Button("Adicionar produto");
        ListView<String> lista=new ListView<>(); Button atualizar=new Button("Atualizar lista");Button remover=new Button("Remover produto por código");Button salvar=new Button("Salvar alterações");
        cadastrar.setOnAction(e->{try{exigir(armazemAtual!=null,"Cadastre/seleciona um armazém antes dos produtos.");String n=pn.getText(),d=desc.getText();double pr=Double.parseDouble(preco.getText()),pe=Double.parseDouble(peso.getText());int qu=Integer.parseInt(qtd.getText()),mi=Integer.parseInt(min.getText()),te=Integer.parseInt(tempo.getText());Produto p;
            switch(tipo.getValue()){
                case "Alimento" -> p=new Alimento(n,d,pr,pe,qu,mi,te,validade.getValue(),Double.parseDouble(extra2.getText()),extra1.getText(),Boolean.parseBoolean(extra3.getText()));
                case "Bebida" -> p=new Bebida(n,d,pr,pe,qu,mi,te,validade.getValue(),Double.parseDouble(extra2.getText()),Double.parseDouble(extra1.getText()),Boolean.parseBoolean(extra3.getText()));
                default -> p=new Eletronico(n,d,pr,pe,qu,mi,te,Integer.parseInt(extra1.getText()),Integer.parseInt(extra2.getText()));
            }
            armazemAtual.adicionarProduto(p);atualizarLista(lista);salvar();info("Produto cadastrado. Código: "+p.getCodigo());
        }catch(Exception ex){erro(ex.getMessage());}});
        tipo.setOnAction(e->{String t=tipo.getValue();extra1.setPromptText(t.equals("Alimento")?"Categoria":t.equals("Bebida")?"Volume (ml)":"Voltagem (110/220)");extra2.setPromptText(t.equals("Eletrônico")?"Garantia (0 a 60 meses)":"Temperatura (°C)");extra3.setVisible(!t.equals("Eletrônico"));validade.setDisable(t.equals("Eletrônico"));});
        atualizar.setOnAction(e->atualizarLista(lista));remover.setOnAction(e->{try{TextInputDialog td=new TextInputDialog();td.setHeaderText("Código do produto a remover");Optional<String> v=td.showAndWait();if(v.isPresent()&&armazemAtual!=null){if(!armazemAtual.removerProduto(Integer.parseInt(v.get())))throw new IllegalArgumentException("Código não encontrado.");atualizarLista(lista);salvar();}}catch(Exception ex){erro(ex.getMessage());}});salvar.setOnAction(e->{salvar();info("Alterações salvas.");});
        VBox v=new VBox(7,new Label("GERENTE: "+gerente.getNome()),new Label("CADASTRO DO ARMAZÉM"),nomeArm,rua,numero,cidade,capacidade,criarArm,espaco,new Separator(),new Label("CADASTRO DE PRODUTOS"),tipo,pn,desc,preco,peso,qtd,min,tempo,extra1,extra2,extra3,validade,cadastrar,atualizar,lista,remover,salvar);v.setPadding(new Insets(12));
        janela.setScene(new Scene(new ScrollPane(v),650,780));
    }

    private void telaCliente(Cliente cliente){
        ComboBox<Armazem> armazens=new ComboBox<>(FXCollections.observableArrayList(dados.getArmazens()));ListView<String> produtos=new ListView<>();TextField codigo=campo("Código do produto"),quantidade=campo("Quantidade");Label resumo=new Label("Pedido vazio");Button listar=new Button("Ver produtos disponíveis"),adicionar=new Button("Adicionar ao pedido"),finalizar=new Button("Finalizar pedido");
        armazens.setOnAction(e->{armazemAtual=armazens.getValue();pedidoAtual=null;produtos.getItems().clear();resumo.setText("Selecione os produtos para iniciar um pedido.");});
        listar.setOnAction(e->{try{exigir(armazens.getValue()!=null,"Não há armazéns cadastrados ou nenhum foi selecionado.");armazemAtual=armazens.getValue();produtos.getItems().clear();for(Produto p:armazemAtual.getProdutos())if(p.getQuantidadeEstoque()>0&&(!(p instanceof ProdutoPerecivel pp)||!pp.isVencido()))produtos.getItems().add(p+" | "+p.exibirDetalhes());}catch(Exception ex){erro(ex.getMessage());}});
        adicionar.setOnAction(e->{try{exigir(armazemAtual!=null,"Selecione um armazém.");if(pedidoAtual==null)pedidoAtual=new Pedido(cliente,armazemAtual);Produto p=armazemAtual.buscarProduto(Integer.parseInt(codigo.getText()));exigir(p!=null,"Produto não encontrado.");if(p instanceof ProdutoPerecivel pp)exigir(!pp.isVencido(),"Produto vencido não pode ser vendido.");pedidoAtual.adicionarItem(p,Integer.parseInt(quantidade.getText()));resumo.setText(resumoPedido(pedidoAtual));}catch(Exception ex){erro(ex.getMessage());}});
        finalizar.setOnAction(e->{try{exigir(pedidoAtual!=null,"Pedido vazio.");pedidoAtual.finalizar();dados.getPedidos().add(pedidoAtual);salvar();resumo.setText("FINALIZADO\n"+resumoPedido(pedidoAtual));info("Pedido finalizado e estoque atualizado.");listar.fire();}catch(Exception ex){erro(ex.getMessage());}});
        VBox v=new VBox(8,new Label("CLIENTE: "+cliente.getNome()),new Label("Armazéns cadastrados"),armazens,listar,new Label("Produtos disponíveis"),produtos,codigo,quantidade,adicionar,resumo,finalizar);v.setPadding(new Insets(15));janela.setScene(new Scene(new ScrollPane(v),600,650));
    }

    private String resumoPedido(Pedido p){return String.format("Total: R$ %.2f\nTempo estimado: %d minutos",p.getValorTotal(),p.getTempoEsperaTotalMinutos());}
    private void atualizarLista(ListView<String> l){l.getItems().clear();if(armazemAtual!=null)for(Produto p:armazemAtual.getProdutos()){String alerta=p.isEstoqueBaixo()?"  ⚠ ESTOQUE BAIXO":"";if(p instanceof ProdutoPerecivel pp&&pp.isVencido())alerta+="  ⚠ VENCIDO";l.getItems().add(p+alerta+" | "+p.exibirDetalhes());}}
    private TextField campo(String prompt){TextField t=new TextField();t.setPromptText(prompt);return t;}
    private void salvar(){try{dados.salvar(ARQUIVO);}catch(Exception e){erro("Falha ao salvar: "+e.getMessage());}}
    private void exigir(boolean cond,String msg){if(!cond)throw new IllegalArgumentException(msg);}
    private void erro(String s){alerta(Alert.AlertType.ERROR,"Erro",s==null?"Operação inválida.":s);}private void info(String s){alerta(Alert.AlertType.INFORMATION,"Sucesso",s);}private void alerta(Alert.AlertType t,String titulo,String msg){Alert a=new Alert(t);a.setTitle(titulo);a.setHeaderText(null);a.setContentText(msg);a.showAndWait();}
    public static void main(String[] args){launch(args);}
}
