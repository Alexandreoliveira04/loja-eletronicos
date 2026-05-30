package lojaeletronicos.model;

public class Laptop extends Produto {

    private String processador;
    private int memoriaRAM;
    private int armazenamento;
    private double tamanhoTela;

    public Laptop(String marca, String modelo, double preco,
                  String processador, int memoriaRAM,
                  int armazenamento, double tamanhoTela) {
        super(marca, modelo, preco);
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.armazenamento = armazenamento;
        this.tamanhoTela = tamanhoTela;
    }

    @Override
    public String getDescricaoTecnica() {
        return String.format("CPU: %s | RAM: %dGB | Arm: %dGB | Tela: %.1f\"",
                processador, memoriaRAM, armazenamento, tamanhoTela);
    }

    public String getProcessador() { return processador; }
    public int getMemoriaRAM() { return memoriaRAM; }
    public int getArmazenamento() { return armazenamento; }
    public double getTamanhoTela() { return tamanhoTela; }
}
