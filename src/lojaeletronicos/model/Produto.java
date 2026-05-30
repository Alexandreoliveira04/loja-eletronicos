package lojaeletronicos.model;

import java.text.NumberFormat;
import java.util.Locale;

public abstract class Produto {

    protected String marca;
    protected String modelo;
    protected double preco;

    public Produto(String marca, String modelo, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
    }

    public abstract String getDescricaoTecnica();

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public String getPrecoFormatado() {
        return NumberFormat.getCurrencyInstance(new Locale("pt", "BR")).format(preco);
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " — " + getPrecoFormatado();
    }
}
