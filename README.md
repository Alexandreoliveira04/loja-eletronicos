# Loja de Eletrônicos

Trabalho de Orientação a Objetos — sistema de loja virtual com GUI em Java Swing.

## Como executar

**Pré-requisito:** JDK 17 ou superior instalado.

```bash
# 1. Compilar
javac -encoding UTF-8 -d out -sourcepath src src/lojaeletronicos/Main.java

# 2. Executar
java -cp out lojaeletronicos.Main
```

## Estrutura de diretórios

```
loja-eletronicos/
├── src/
│   └── lojaeletronicos/
│       ├── model/
│       │   ├── Produto.java            # Classe abstrata base
│       │   ├── Smartphone.java         # Herda Produto
│       │   ├── Laptop.java             # Herda Produto
│       │   ├── TV.java                 # Herda Produto
│       │   ├── Cliente.java            # Dados do cliente
│       │   ├── ItemCarrinho.java       # Produto + quantidade
│       │   └── CarrinhoDeCompras.java  # Gerencia itens e total
│       ├── catalog/
│       │   └── CatalogoProdutos.java   # 12 produtos pré-cadastrados
│       ├── gui/
│       │   ├── MainFrame.java          # Janela principal (abas)
│       │   ├── PainelProdutos.java     # Catálogo com filtro e busca
│       │   ├── PainelCarrinho.java     # Itens, total e finalização
│       │   └── PainelCliente.java      # Cadastro do cliente
│       └── Main.java                   # Ponto de entrada
└── out/                                # Classes compiladas (.class)
```

## Funcionalidades

- Navegar pelo catálogo filtrado por categoria (Smartphones, Laptops, TVs)
- Adicionar produtos ao carrinho com quantidade variável
- Visualizar subtotais e total em reais (R$)
- Cadastrar cliente com nome, e-mail e CPF
- Finalizar compra com resumo do pedido
