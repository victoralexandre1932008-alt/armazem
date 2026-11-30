# Projeto Armazém
## 👨‍💻 Desenvolvedor

* **Victor Alexandre Freitas Barbosa**

---

## 💡 Sobre o Projeto

Este projeto é um **Sistema de Gestão de Armazém** desenvolvido em Java (JavaFX). O objetivo principal é simular o dia a dia de um centro de distribuição moderno, atendendo tanto **Gerentes de Armazém** (que controlam o estoque e cadastram produtos) quanto **Clientes** (que navegam pelo catálogo, adicionam itens ao carrinho e realizam pedidos com cálculo em tempo real).

Tudo isso foi construído aplicando na prática os pilares fundamentais da **POO (Programação Orientada a Objetos)**, regras de negócio rigorosas e persistência de dados em arquivo.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 11+ (POO Avançado)
* **Interface Gráfica:** JavaFX (GUI nativa com tabelas dinâmicas, cores orientadas a status e caixas de diálogo)
* **Persistência:** Serialização Java de Objetos (`.dat`)
* **Arquitetura:** Separação total entre Camada de Modelo (Regras de Negócio) e Camada Visual (JavaFX)

---

## ⚙️ Funcionalidades e Regras de Negócio Implementadas
⚙️ Regras de Negócio Implementadas (RN01 a RN10)O projeto cumpre rigorosamente as 10 Regras de Negócio estipuladas no relatório técnico:

🛡️ RN01 - Validação Rigorosa de Dados: Nomes com no mínimo 3 caracteres, e-mails válidos (@), senhas de no mínimo 6 caracteres, preços/pesos estritamente positivos e limites técnicos (voltagem 110V/220V e garantia entre 0 e 60 meses).

🏷️ RN02 - Código Sequencial Automático: O armazém atribui e controla automaticamente o ID sequencial de cada produto a partir de 1.

⚖️ RN03 - Controle de Capacidade em kg: Impede a inclusão de mercadorias que excedam a capacidade física máxima de carga do armazém.

🚨 RN04 - Alertas visuais e Controle de Validade:Visão do Gerente: Destaque em vermelho para produtos vencidos e em amarelo para estoque crítico (estoque atual $\le$ estoque mínimo).Visão do Cliente: Ocultação automática de produtos vencidos ou sem estoque.

💸 RN05 - Taxas de Manuseio Polimórficas:Alimentos: 2% do preço unitário.Bebidas: 3% do preço unitário.Eletrônicos: 5% do preço unitário.

📦 RN06 - Embalagem Especial para Frágeis: Taxa adicional fixa de R$ 4,00 por unidade para itens que implementam Fragil (Bebidas e Eletrônicos).

🛒 RN07 - Consolidação no Carrinho: Acúmulo automático de quantidades quando um item é readicionado e cálculo individual por item (preço + taxa manuseio + taxa embalagem) × quantidade.

⏱️ RN08 - Cálculo do Total e Tempo de Espera: Exibição em tempo real do valor total do pedido e do tempo total estimado de separação do lote em minutos.

🔄 RN09 - Baixa no Estoque e Finalização: Baixa automática das unidades no estoque do armazém e transição do status do pedido para FINALIZADO.

💾 RN10 - Persistência Binária Serializada: Gravação e carregamento automático das listas de armazéns e usuários no arquivo dados_armazem.dat.
---

## 🚀 Como Executar o Projeto

1. Certifique-se de ter o **JDK 11+** e a biblioteca do **JavaFX** instalados.
2. Compile a classe principal incluindo os módulos do JavaFX:
3. quando estiver no terminal execute o comando "mvn javfx:run"

```
javac --module-path /caminho/para/javafx/lib --add-modules javafx.controls SistemaArmazemCompleto.java

```

1. Execute o programa:

```
java --module-path /caminho/para/javafx/lib --add-modules javafx.controls SistemaArmazemCompleto

```


1. **Credenciais Padrão de Teste:**
  * **Gerente:** `gerente@armazem.com` | Senha: `123456`
  * **Cliente:** `cliente@email.com` | Senha: `123456`m, composição de pedido, total, tempo, finalização e persistência estão incluídos.

 ### 🤖 Declaração de Uso de IA Generativa

Declaro para fins acadêmicos que ferramentas de Inteligência Artificial Generativa (como o Gemini) foram utilizadas durante o desenvolvimento do projeto.

**Onde foi usada:** Na estruturação das hierarquias de POO (interfaces `Fragil` e `GerenciavelEstoque`), no mapeamento e estilização visual dinâmica da `TableView` em JavaFX e na formatação deste documento de introdução.
