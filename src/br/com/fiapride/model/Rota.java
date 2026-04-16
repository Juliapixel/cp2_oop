package model;

public class Rota {
    private Veiculo veiculo;
    private Pacote pacote;

    public Rota(Veiculo veiculo, Pacote pacote) {
        this.veiculo = veiculo;
        this.pacote = pacote;
        this.pacote.setStatus("Postado");
    }

    public void enviar() {
        if (veiculo.podeLevar(pacote)) {
            pacote.setStatus("Em trânsito");
            System.out.println("Enviando pacote " + pacote.getCodigo() + " no veículo de placa " + veiculo.getPlaca());
        } else {
            pacote.setStatus("Erro");
            System.out.println("Pacote " + pacote.getCodigo() + " não pode ser transportado no veículo de placa " + veiculo.getPlaca());
        }
    }

    public void completar() {
        if (pacote.getStatus() == "Erro" || !veiculo.podeLevar(pacote)) {
            System.out.println("Pacote " + pacote.getCodigo() + " não pôde ser entregue");
        }
        pacote.setStatus("Entregue");
        System.out.println("Pacote " + pacote.getCodigo() + " foi entregue");
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Pacote getPacote() {
        return pacote;
    }
}
