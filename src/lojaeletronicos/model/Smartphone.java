package lojaeletronicos.model;

public class Smartphone extends Produto {

    private double tamanhoTela;
    private int memoriaRAM;
    private int armazenamento;
    private int cameraMegapixels;

    public Smartphone(String marca, String modelo, double preco,
                      double tamanhoTela, int memoriaRAM,
                      int armazenamento, int cameraMegapixels) {
        super(marca, modelo, preco);
        this.tamanhoTela = tamanhoTela;
        this.memoriaRAM = memoriaRAM;
        this.armazenamento = armazenamento;
        this.cameraMegapixels = cameraMegapixels;
    }

    @Override
    public String getDescricaoTecnica() {
        return String.format("Tela: %.1f\" | RAM: %dGB | Arm: %dGB | Câm: %dMP",
                tamanhoTela, memoriaRAM, armazenamento, cameraMegapixels);
    }

    public double getTamanhoTela() { return tamanhoTela; }
    public int getMemoriaRAM() { return memoriaRAM; }
    public int getArmazenamento() { return armazenamento; }
    public int getCameraMegapixels() { return cameraMegapixels; }
}
