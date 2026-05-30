package lojaeletronicos.gui;

import lojaeletronicos.model.CarrinhoDeCompras;
import lojaeletronicos.model.Cliente;
import lojaeletronicos.model.ItemCarrinho;
import lojaeletronicos.model.Produto;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PainelCarrinho extends JPanel {

    private final CarrinhoDeCompras carrinho;
    private final MainFrame frame;
    private final CarrinhoTableModel tableModel;
    private final JTable tabela;
    private final JLabel lblTotal;
    private final JLabel lblCliente;
    private final NumberFormat formatoBRL = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public PainelCarrinho(CarrinhoDeCompras carrinho, MainFrame frame) {
        this.carrinho = carrinho;
        this.frame = frame;
        this.tableModel = new CarrinhoTableModel();
        this.tabela = new JTable(tableModel);
        this.lblTotal = new JLabel("Total: " + formatoBRL.format(0));
        this.lblCliente = new JLabel();

        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarTabela(), BorderLayout.CENTER);
        add(criarRodape(), BorderLayout.SOUTH);

        configurarTabela();
        atualizarCliente();
    }

    private JPanel criarCabecalho() {
        JLabel titulo = new JLabel("Carrinho de Compras");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));

        lblCliente.setFont(lblCliente.getFont().deriveFont(Font.PLAIN, 12f));
        lblCliente.setForeground(Color.DARK_GRAY);

        JPanel cabecalho = new JPanel(new BorderLayout(0, 2));
        cabecalho.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        cabecalho.add(titulo, BorderLayout.NORTH);
        cabecalho.add(lblCliente, BorderLayout.SOUTH);
        return cabecalho;
    }

    private JScrollPane criarTabela() {
        return new JScrollPane(tabela);
    }

    private JPanel criarRodape() {
        JButton btnRemover = new JButton("Remover Item");
        JButton btnLimpar = new JButton("Limpar Carrinho");
        JButton btnFinalizar = new JButton("Finalizar Compra");

        btnFinalizar.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnFinalizar.setFont(btnFinalizar.getFont().deriveFont(Font.BOLD, 13f));
        btnFinalizar.setBackground(new Color(34, 139, 34));
        btnFinalizar.setForeground(Color.WHITE);
        btnFinalizar.setOpaque(true);
        btnFinalizar.setBorderPainted(false);
        btnFinalizar.setFocusPainted(false);
        btnFinalizar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnFinalizar.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        btnRemover.addActionListener(e -> removerItemSelecionado());
        btnLimpar.addActionListener(e -> {
            carrinho.limpar();
            refresh();
        });
        btnFinalizar.addActionListener(e -> finalizarCompra());

        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 14f));

        JPanel esquerda = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        esquerda.add(btnRemover);
        esquerda.add(btnLimpar);

        JPanel direita = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        direita.add(lblTotal);
        direita.add(btnFinalizar);

        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
        rodape.add(esquerda, BorderLayout.WEST);
        rodape.add(direita, BorderLayout.EAST);
        return rodape;
    }

    private void configurarTabela() {
        tabela.setRowHeight(28);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setReorderingAllowed(false);

        int[] larguras = {280, 110, 60, 110};
        for (int i = 0; i < larguras.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }

        DefaultTableCellRenderer renderDireita = new DefaultTableCellRenderer();
        renderDireita.setHorizontalAlignment(SwingConstants.RIGHT);
        tabela.getColumnModel().getColumn(1).setCellRenderer(renderDireita);
        tabela.getColumnModel().getColumn(2).setCellRenderer(renderDireita);
        tabela.getColumnModel().getColumn(3).setCellRenderer(renderDireita);
    }

    private void removerItemSelecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um item para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Produto produto = carrinho.getItens().get(linha).getProduto();
        carrinho.removerProduto(produto);
        refresh();
    }

    private void finalizarCompra() {
        if (carrinho.getItens().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O carrinho está vazio.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente cliente = carrinho.getCliente();
        if (cliente == null || !cliente.validarCPF() || cliente.getNome().trim().isEmpty()) {
            int resposta = JOptionPane.showConfirmDialog(this,
                    "Nenhum cliente cadastrado.\nDeseja ir para a aba Cliente agora?",
                    "Cliente não identificado",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (resposta == JOptionPane.YES_OPTION) {
                frame.irParaAbaCliente();
            }
            return;
        }

        // Monta resumo do pedido
        StringBuilder sb = new StringBuilder();
        sb.append("=== RESUMO DO PEDIDO ===\n\n");
        sb.append("Cliente : ").append(cliente.getNome()).append("\n");
        sb.append("E-mail  : ").append(cliente.getEmail()).append("\n");
        sb.append("CPF     : ").append(cliente.getCpf()).append("\n");
        sb.append("\n--- Itens ---\n");

        for (ItemCarrinho item : carrinho.getItens()) {
            sb.append(String.format("  %-35s  %2dx  %s%n",
                    item.getProduto().getMarca() + " " + item.getProduto().getModelo(),
                    item.getQuantidade(),
                    formatoBRL.format(item.getSubtotal())));
        }

        sb.append("\nTotal: ").append(formatoBRL.format(carrinho.calcularTotal()));
        sb.append("\n\nConfirmar a compra?");

        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        area.setBackground(UIManager.getColor("Panel.background"));

        int confirmacao = JOptionPane.showConfirmDialog(this,
                new JScrollPane(area),
                "Confirmação de Compra",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (confirmacao == JOptionPane.YES_OPTION) {
            carrinho.limpar();
            refresh();
            JOptionPane.showMessageDialog(this,
                    "Compra realizada com sucesso!\nObrigado, " + cliente.getNome() + "!",
                    "Pedido Confirmado",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void refresh() {
        tableModel.fireTableDataChanged();
        lblTotal.setText("Total: " + formatoBRL.format(carrinho.calcularTotal()));
        atualizarCliente();
    }

    private void atualizarCliente() {
        Cliente c = carrinho.getCliente();
        if (c != null && !c.getNome().trim().isEmpty()) {
            lblCliente.setText("Cliente: " + c.getNome() + "  |  " + c.getEmail());
            lblCliente.setForeground(new Color(0, 100, 0));
        } else {
            lblCliente.setText("Nenhum cliente identificado — preencha a aba Cliente antes de finalizar.");
            lblCliente.setForeground(Color.GRAY);
        }
    }

    private class CarrinhoTableModel extends AbstractTableModel {

        private final String[] colunas = {"Produto", "Preço Unit.", "Qtd", "Subtotal"};

        @Override
        public int getRowCount() {
            return carrinho.getItens().size();
        }

        @Override
        public int getColumnCount() {
            return colunas.length;
        }

        @Override
        public String getColumnName(int col) {
            return colunas[col];
        }

        @Override
        public Object getValueAt(int row, int col) {
            List<ItemCarrinho> itens = carrinho.getItens();
            if (row >= itens.size()) return null;
            ItemCarrinho item = itens.get(row);
            return switch (col) {
                case 0 -> item.getProduto().toString();
                case 1 -> formatoBRL.format(item.getProduto().getPreco());
                case 2 -> item.getQuantidade();
                case 3 -> formatoBRL.format(item.getSubtotal());
                default -> null;
            };
        }
    }
}
