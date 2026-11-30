# Projeto Armazém — versão corrigida

Projeto Maven com Java 17 e JavaFX 21. O modelo fica em `br.edu.armazem.modelo` e não importa JavaFX. A interface fica em `br.edu.armazem.ArmazemApp`.

## Executar
1. Instale JDK 17 ou superior e Maven.
2. Abra esta pasta no VS Code ou IntelliJ.
3. Execute `mvn javafx:run`.

Os dados são salvos em `dados_armazem.dat` na pasta de execução.

## Regras implementadas
- RN01: validações nos setters e construtores.
- RN02: código sequencial gerado pelo armazém.
- RN03: capacidade calculada por peso × quantidade e conferida ao cadastrar/reabastecer/atualizar.
- RN04: validade não pode ser passada no cadastro; vencidos são omitidos da tela do cliente e destacados no gerente.
- RN05: manuseio de 2%, 3% e 5% para Alimento, Bebida e Eletrônico.
- RN06: taxa de embalagem de R$ 4,00 para implementações de Fragil.
- RN07/RN08: quantidade, preço total e tempo de separação calculados por ItemPedido/Pedido.
- RN09: pedido exige itens, confere estoque e não pode ser alterado após finalizado.
- RN10: usuários, armazéns, produtos e pedidos serializados em arquivo.

## Observações
- O construtor padrão existe nas classes concretas para cumprir a sobrecarga solicitada; use preferencialmente os construtores parametrizados para criar objetos válidos.
- O modelo não depende de JavaFX. A tela usa componentes JavaFX e Alert para erros e confirmações.
- A tela é uma implementação inicial funcional para demonstrar os fluxos pedidos no PDF. O formulário de edição de produto pode ser ampliado; o cadastro, remoção, listagem/alertas, seleção de armazém, composição de pedido, total, tempo, finalização e persistência estão incluídos.
