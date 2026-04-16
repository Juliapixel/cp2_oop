package model;

public class Caminhao extends Veiculo {
    private int eixos;

    public Caminhao(int eixos, String placa, double capacidade) {
        super(placa, capacidade);
        this.eixos = eixos;
    }

    public int getEixos() {
        return this.eixos;
    }
}
