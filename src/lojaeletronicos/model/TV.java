package lojaeletronicos.model;

public class TV extends Produto {

    private double tamanhoTela;
    private String resolucao;
    private boolean smartTV;

    public TV(String marca, String modelo, double preco,
              double tamanhoTela, String resolucao, boolean smartTV) {
        super(marca, modelo, preco);
        this.tamanhoTela = tamanhoTela;
        this.resolucao = resolucao;
        this.smartTV = smartTV;
    }

    @Override
    public String getDescricaoTecnica() {
        return String.format("Tela: %.0f\" | Resolução: %s | Smart: %s",
                tamanhoTela, resolucao, smartTV ? "Sim" : "Não");
    }

    public double getTamanhoTela() { return tamanhoTela; }
    public String getResolucao() { return resolucao; }
    public boolean isSmartTV() { return smartTV; }
}
