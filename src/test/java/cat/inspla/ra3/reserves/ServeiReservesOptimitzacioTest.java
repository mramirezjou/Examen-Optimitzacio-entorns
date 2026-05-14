package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ServeiReservesOptimitzacioTest {

    @Test
    void TODO_recursosOrdenatsPerNomRetornaCopiaOrdenada() {
        ServeiReserves servei = new ServeiReserves();
        Reservable aulaB = new Aula("Aula B", 30);
        Reservable aulaA = new Aula("Aula A", 20);

        servei.afegirRecurs(aulaB);
        servei.afegirRecurs(aulaA);

        List<Reservable> ordenats = servei.obtenirRecursosOrdenatsPerNom();

        assertEquals(2, ordenats.size());
        assertEquals("Aula A", ordenats.get(0).getNom());
        assertEquals("Aula B", ordenats.get(1).getNom());

        List<Reservable> originals = servei.getRecursos();
        assertEquals("Aula B", originals.get(0).getNom());
        assertEquals("Aula A", originals.get(1).getNom());
    }

    @Test
    void TODO_generarInformeInclouNomTipusIEstat() {
        ServeiReserves servei = new ServeiReserves();
        Reservable aula = new Aula("Aula 101", 40);
        Reservable equip = new Equipament("Projector", 5);

        equip.reservar();

        servei.afegirRecurs(aula);
        servei.afegirRecurs(equip);

        String informe = servei.generarInformeRecursos();

        assertTrue(informe.contains("Aula 101"));
        assertTrue(informe.contains(TipusRecurs.AULA.toString()));
        assertTrue(informe.contains("Disponible"));

        assertTrue(informe.contains("Projector"));
        assertTrue(informe.contains(TipusRecurs.EQUIPAMENT.toString()));
        assertTrue(informe.contains("Reservat"));
    }

    @Test
    void crearEquipamentValid() {
        Equipament equipament = new Equipament("Projector", 5);
        assertEquals("Projector", equipament.getNom());
        assertEquals(5, equipament.getCapacitat());
        assertTrue(equipament.estaDisponible());
        assertEquals(TipusRecurs.EQUIPAMENT, equipament.getTipus());
    }

    @Test
    void crearEquipamentAmbNomNulLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Equipament(null, 5);
        });
    }

    @Test
    void crearEquipamentAmbNomBuitLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Equipament("   ", 5);
        });
    }

    @Test
    void crearEquipamentAmbUnitatsZeroLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Equipament("Portàtil", 0);
        });
    }

    @Test
    void crearEquipamentAmbUnitatsNegativesLlançaExcepcio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Equipament("Portàtil", -3);
        });
    }

    @Test
    void reservarCanviaEstatADisponibleFals() {
        Equipament equipament = new Equipament("Projector", 2);
        equipament.reservar();
        assertFalse(equipament.estaDisponible());
    }

    @Test
    void reservarEquipamentJaReservatLlançaExcepcio() {
        Equipament equipament = new Equipament("Projector", 2);
        equipament.reservar();
        assertThrows(IllegalStateException.class, () -> {
            equipament.reservar();
        });
    }

    @Test
    void alliberarEquipamentCanviaEstatADisponibleCert() {
        Equipament equipament = new Equipament("Projector", 2);
        equipament.reservar();
        equipament.alliberar();
        assertTrue(equipament.estaDisponible());
    }

    @Test
    void calcularCostReservaAmbValorsValids() {
        Equipament equipament = new Equipament("Portàtil", 4);
        double costEsperat = 3 * 4 * 3.5;
        assertEquals(costEsperat, equipament.calcularCostReserva(3));
    }

    @Test
    void calcularCostReservaAmbHoresZeroLlançaExcepcio() {
        Equipament equipament = new Equipament("Portàtil", 4);
        assertThrows(IllegalArgumentException.class, () -> {
            equipament.calcularCostReserva(0);
        });
    }

    @Test
    void calcularCostReservaAmbHoresNegativesLlançaExcepcio() {
        Equipament equipament = new Equipament("Portàtil", 4);
        assertThrows(IllegalArgumentException.class, () -> {
            equipament.calcularCostReserva(-2);
        });
    }
}