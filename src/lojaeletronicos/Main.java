package lojaeletronicos;

import lojaeletronicos.catalog.CatalogoProdutos;
import lojaeletronicos.gui.MainFrame;
import lojaeletronicos.model.CarrinhoDeCompras;
import lojaeletronicos.model.Cliente;
import lojaeletronicos.model.Produto;

import javax.swing.*;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}

            List<Produto> catalogo = CatalogoProdutos.getCatalogo();
            Cliente clienteInicial = new Cliente("", "", "");
            CarrinhoDeCompras carrinho = new CarrinhoDeCompras(clienteInicial);
            MainFrame frame = new MainFrame(carrinho, catalogo);
            frame.setVisible(true);
        });
    }
}
