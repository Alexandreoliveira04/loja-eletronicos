package lojaeletronicos.gui;

import lojaeletronicos.model.CarrinhoDeCompras;
import lojaeletronicos.model.Produto;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private final JTabbedPane abas;
    private final PainelCarrinho painelCarrinho;

    public MainFrame(CarrinhoDeCompras carrinho, List<Produto> catalogo) {
        super("Loja de Eletrônicos");

        painelCarrinho = new PainelCarrinho(carrinho, this);
        PainelProdutos painelProdutos = new PainelProdutos(catalogo, carrinho, this);
        PainelCliente painelCliente = new PainelCliente(carrinho);

        abas = new JTabbedPane();
        abas.addTab("Produtos", new ImageIcon(), painelProdutos, "Navegar pelo catálogo");
        abas.addTab("Carrinho", new ImageIcon(), painelCarrinho, "Ver itens no carrinho");
        abas.addTab("Cliente", new ImageIcon(), painelCliente, "Dados do cliente");

        abas.addChangeListener(e -> {
            if (abas.getSelectedComponent() == painelCarrinho) {
                painelCarrinho.refresh();
            }
        });

        setLayout(new BorderLayout());
        add(abas, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setMinimumSize(new Dimension(700, 500));
        setLocationRelativeTo(null);
    }

    public void refreshCarrinho() {
        painelCarrinho.refresh();
    }

    public void irParaAbaCliente() {
        abas.setSelectedIndex(2);
    }
}
