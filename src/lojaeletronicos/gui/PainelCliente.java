package lojaeletronicos.gui;

import lojaeletronicos.model.CarrinhoDeCompras;
import lojaeletronicos.model.Cliente;

import javax.swing.*;
import java.awt.*;

public class PainelCliente extends JPanel {

    private final CarrinhoDeCompras carrinho;

    private JTextField tfNome;
    private JTextField tfEmail;
    private JTextField tfCPF;
    private JLabel lblFeedback;

    public PainelCliente(CarrinhoDeCompras carrinho) {
        this.carrinho = carrinho;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(criarTitulo(), BorderLayout.NORTH);
        add(criarFormulario(), BorderLayout.CENTER);
        add(criarBotoes(), BorderLayout.SOUTH);

        carregarClienteAtual();
    }

    private JLabel criarTitulo() {
        JLabel titulo = new JLabel("Dados do Cliente");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        return titulo;
    }

    private JPanel criarFormulario() {
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.anchor = GridBagConstraints.WEST;

        String[] rotulos = {"Nome:", "E-mail:", "CPF:"};
        tfNome = new JTextField(25);
        tfEmail = new JTextField(25);
        tfCPF = new JTextField(25);
        JTextField[] campos = {tfNome, tfEmail, tfCPF};

        for (int i = 0; i < rotulos.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
            form.add(new JLabel(rotulos[i]), gbc);
            gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
            form.add(campos[i], gbc);
        }

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wrapper.add(form);
        return wrapper;
    }

    private JPanel criarBotoes() {
        JButton btnSalvar = new JButton("Salvar");
        JButton btnLimpar = new JButton("Limpar");
        lblFeedback = new JLabel(" ");
        lblFeedback.setFont(lblFeedback.getFont().deriveFont(Font.BOLD));

        btnSalvar.addActionListener(e -> salvarCliente());
        btnLimpar.addActionListener(e -> limparFormulario());

        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.add(btnSalvar);
        painel.add(btnLimpar);
        painel.add(lblFeedback);
        return painel;
    }

    private void salvarCliente() {
        if (!validarCampos()) return;

        Cliente c = new Cliente(
                tfNome.getText().trim(),
                tfEmail.getText().trim(),
                tfCPF.getText().trim()
        );
        carrinho.setCliente(c);
        mostrarFeedback("Cliente salvo com sucesso!", new Color(0, 128, 0));
    }

    private boolean validarCampos() {
        if (tfNome.getText().trim().isEmpty()) {
            mostrarFeedback("Nome é obrigatório.", Color.RED);
            return false;
        }
        if (tfEmail.getText().trim().isEmpty()) {
            mostrarFeedback("E-mail é obrigatório.", Color.RED);
            return false;
        }
        String digitos = tfCPF.getText().replaceAll("\\D", "");
        if (digitos.length() != 11) {
            mostrarFeedback("CPF deve conter 11 dígitos.", Color.RED);
            return false;
        }
        return true;
    }

    private void limparFormulario() {
        tfNome.setText("");
        tfEmail.setText("");
        tfCPF.setText("");
        lblFeedback.setText(" ");
    }

    private void mostrarFeedback(String msg, Color cor) {
        lblFeedback.setText(msg);
        lblFeedback.setForeground(cor);
        Timer t = new Timer(3000, e -> lblFeedback.setText(" "));
        t.setRepeats(false);
        t.start();
    }

    private void carregarClienteAtual() {
        Cliente c = carrinho.getCliente();
        if (c != null && !c.getNome().isEmpty()) {
            tfNome.setText(c.getNome());
            tfEmail.setText(c.getEmail());
            tfCPF.setText(c.getCpf());
        }
    }
}
