package model;

public class Veiculo {
    private String placa;
    private double capacidadePeso;

    public Veiculo(String placa, double capacidade) {
        this.placa = placa;
        this.capacidadePeso = capacidade;
    }

    public boolean podeLevar(Pacote pacote) {
        return pacote.getPeso() <= this.capacidadePeso;
    }

    public String getPlaca() {
        return this.placa;
    }

    public double getCapacidade() {
        return this.capacidadePeso;
    }
}
