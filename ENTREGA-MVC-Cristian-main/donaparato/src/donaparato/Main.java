package donaparato;

import coordinador.Coordinador;
import java.awt.EventQueue;

public class Main {

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Coordinador.getInstancia().iniciar();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
