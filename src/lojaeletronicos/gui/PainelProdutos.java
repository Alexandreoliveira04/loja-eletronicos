package lojaeletronicos.gui;

import lojaeletronicos.model.CarrinhoDeCompras;
import lojaeletronicos.model.Laptop;
import lojaeletronicos.model.Produto;
import lojaeletronicos.model.Smartphone;
import lojaeletronicos.model.TV;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class PainelProdutos extends JPanel {

    private final List<Produto> catalogo;
    private final CarrinhoDeCompras carrinho;
    private final MainFrame frame;

    private final DefaultListModel<Produto> modeloLista = new DefaultListModel<>();
    private final JList<Produto> listaProdutos = new JList<>(modeloLista);
    private JComboBox<String> comboCategorias;
    private JTextField campoBusca;
    private JSpinner spinnerQtd;
    private JLabel lblStatus;

    public PainelProdutos(List<Produto> catalogo, CarrinhoDeCompras carrinho, MainFrame frame) {
        this.catalogo = catalogo;
        this.carrinho = carrinho;
        this.frame = frame;

        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(criarTitulo(), BorderLayout.NORTH);
        add(criarPainelFiltro(), BorderLayout.PAGE_START);
        add(criarListaProdutos(), BorderLayout.CENTER);
        add(criarBarraAdicionar(), BorderLayout.SOUTH);

        filtrarLista();
    }

    private JLabel criarTitulo() {
        JLabel titulo = new JLabel("Catálogo de Produtos");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        return titulo;
    }

    private JPanel criarPainelFiltro() {
        comboCategorias = new JComboBox<>(new String[]{"Todos", "Smartphones", "Laptops", "TVs"});
        campoBusca = new JTextField(16);

        comboCategorias.addActionListener(e -> filtrarLista());
        campoBusca.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrarLista(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrarLista(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) {}
        });

        JPanel filtro = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filtro.add(new JLabel("Categoria:"));
        filtro.add(comboCategorias);
        filtro.add(new JLabel("Buscar:"));
        filtro.add(campoBusca);
        return filtro;
    }

    private JScrollPane criarListaProdutos() {
        listaProdutos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaProdutos.setCellRenderer(new ProdutoRenderer());
        listaProdutos.setFixedCellHeight(64);
        return new JScrollPane(listaProdutos);
    }

    private JPanel criarBarraAdicionar() {
        spinnerQtd = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
        ((JSpinner.DefaultEditor) spinnerQtd.getEditor()).getTextField().setColumns(3);

        JButton btnAdicionar = new JButton("Adicionar ao Carrinho");
        lblStatus = new JLabel(" ");
        lblStatus.setFont(lblStatus.getFont().deriveFont(Font.BOLD));

        btnAdicionar.addActionListener(e -> adicionarAoCarrinho());

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        barra.add(new JLabel("Quantidade:"));
        barra.add(spinnerQtd);
        barra.add(btnAdicionar);
        barra.add(lblStatus);
        return barra;
    }

    private void filtrarLista() {
        String categoria = (String) comboCategorias.getSelectedItem();
        String busca = campoBusca.getText().trim().toLowerCase();

        List<Produto> filtrados = catalogo.stream()
                .filter(p -> filtrarCategoria(p, categoria))
                .filter(p -> busca.isEmpty()
                        || p.getMarca().toLowerCase().contains(busca)
                        || p.getModelo().toLowerCase().contains(busca))
                .collect(Collectors.toList());

        modeloLista.clear();
        filtrados.forEach(modeloLista::addElement);
    }

    private boolean filtrarCategoria(Produto p, String categoria) {
        return switch (categoria) {
            case "Smartphones" -> p instanceof Smartphone;
            case "Laptops" -> p instanceof Laptop;
            case "TVs" -> p instanceof TV;
            default -> true;
        };
    }

    private void adicionarAoCarrinho() {
        Produto selecionado = listaProdutos.getSelectedValue();
        if (selecionado == null) {
            mostrarStatus("Selecione um produto primeiro.", Color.RED);
            return;
        }
        int qtd = (int) spinnerQtd.getValue();
        carrinho.adicionarProduto(selecionado, qtd);
        frame.refreshCarrinho();
        mostrarStatus(qtd + "x " + selecionado.getMarca() + " " + selecionado.getModelo() + " adicionado!", new Color(0, 128, 0));
    }

    private void mostrarStatus(String msg, Color cor) {
        lblStatus.setText(msg);
        lblStatus.setForeground(cor);
        Timer t = new Timer(3000, e -> lblStatus.setText(" "));
        t.setRepeats(false);
        t.start();
    }

    private static class ProdutoRenderer extends JPanel implements ListCellRenderer<Produto> {

        private final JLabel lblNome = new JLabel();
        private final JLabel lblSpec = new JLabel();
        private final JLabel lblPreco = new JLabel();
        private final NumberFormat fmt = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        ProdutoRenderer() {
            setLayout(new BorderLayout(8, 0));
            setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

            JPanel textos = new JPanel(new GridLayout(2, 1, 0, 2));
            textos.setOpaque(false);
            lblNome.setFont(lblNome.getFont().deriveFont(Font.BOLD, 13f));
            lblSpec.setFont(lblSpec.getFont().deriveFont(Font.PLAIN, 11f));
            lblSpec.setForeground(Color.DARK_GRAY);
            textos.add(lblNome);
            textos.add(lblSpec);

            lblPreco.setFont(lblPreco.getFont().deriveFont(Font.BOLD, 13f));
            lblPreco.setHorizontalAlignment(SwingConstants.RIGHT);

            add(textos, BorderLayout.CENTER);
            add(lblPreco, BorderLayout.EAST);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Produto> list, Produto value,
                                                      int index, boolean isSelected, boolean cellHasFocus) {
            lblNome.setText(value.getMarca() + " " + value.getModelo());
            lblSpec.setText(value.getDescricaoTecnica());
            lblPreco.setText(fmt.format(value.getPreco()));

            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            lblNome.setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            lblPreco.setForeground(isSelected ? list.getSelectionForeground() : new Color(0, 100, 0));
            setOpaque(true);
            return this;
        }
    }
}
