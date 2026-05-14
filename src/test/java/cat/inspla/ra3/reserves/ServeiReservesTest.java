package cat.inspla.ra3.reserves;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class ServeiReservesTest {

    @ParameterizedTest
    @CsvSource({
            "1, 19.0",
            "2, 38.0",
            "5, 95.0"
    })
    void calcularCostTotalAmbDiferentsHores(int hores, double costEsperat) {
        ServeiReserves servei = new ServeiReserves();
        Aula aula = new Aula("Aula 101", 10);
        Equipament equipament = new Equipament("Projector", 2);

        servei.afegirRecurs(aula);
        servei.afegirRecurs(equipament);

        double costObtingut = servei.calcularCostTotal(hores);

        assertEquals(costEsperat, costObtingut);
    }
}