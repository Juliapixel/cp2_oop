package model;

public class Moto extends Veiculo {
    private boolean temBau;

    public Moto(boolean temBau, String placa, double capacidade) {
        super(placa, capacidade);
        this.temBau = temBau;
    }

    public boolean temBau() {
        return temBau;
    }
}
