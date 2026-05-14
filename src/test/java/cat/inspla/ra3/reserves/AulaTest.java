package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AulaTest {

    @Test
    void TODO_calcularCostReservaAmbHoresValides() {
        // TODO: crea una Aula i comprova el cost d'una reserva de 2 hores.
        Aula aula = new Aula("Aula 101", 30);
        assertEquals(24.0, aula.calcularCostReserva(2));


    }

    @Test
    void TODO_crearAulaAmbCapacitatInvalidaLlançaExcepcio() {
        // TODO: comprova amb assertThrows què passa si la capacitat és 0.
        assertThrows(IllegalArgumentException.class, () -> {
            new Aula("Aula 101", 0);
        });
    }
    @Test
    void verificarCasosNormalsCalculCost() {
        Aula aula = new Aula("Aula Informàtica", 25);

        assertEquals(12.0, aula.calcularCostReserva(1));
        assertEquals(60.0, aula.calcularCostReserva(5));
        assertEquals(120.0, aula.calcularCostReserva(10));
    }
}
