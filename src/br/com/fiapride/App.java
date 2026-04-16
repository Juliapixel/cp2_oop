import model.Caminhao;
import model.Moto;
import model.Pacote;
import model.Rota;

public class App {
    public static void main(String[] args) {
        Caminhao caminhao = new Caminhao(6, "ABC-1234", 1000.0);

        Pacote tv = new Pacote(50.0, "BR0001");
        tv.debugStatus();

        Rota entregaTv = new Rota(caminhao, tv);
        tv.debugStatus();

        entregaTv.enviar();
        tv.debugStatus();

        entregaTv.completar();
        tv.debugStatus();

        Pacote toneladaDePenas = new Pacote(1000.0, "BR0002");
        toneladaDePenas.debugStatus();
        Moto motoca = new Moto(true, "DEF-1234", 30.0);

        Rota entregaPenas = new Rota(motoca, toneladaDePenas);
        toneladaDePenas.debugStatus();

        entregaPenas.enviar();
        toneladaDePenas.debugStatus();
    }
}
