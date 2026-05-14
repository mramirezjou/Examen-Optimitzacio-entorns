package cat.inspla.ra3.reserves;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class ServeiReserves {
    private final List<Reservable> recursos = new ArrayList<>();

    public void afegirRecurs(Reservable recurs) {
        if (recurs == null) {
            throw new IllegalArgumentException("El recurs no pot ser nul");
        }
        recursos.add(recurs);
    }

    public List<Reservable> getRecursos() {
        return Collections.unmodifiableList(recursos);
    }

    public double calcularCostTotal(int hores) {
        if (hores <= 0) {
            throw new IllegalArgumentException("Les hores han de ser positives");
        }
        double total = 0;
        for (Reservable recurs : recursos) {
            total += recurs.calcularCostReserva(hores);
        }
        return total;
    }

    public long comptarDisponibles() {
        return recursos.stream().filter(Reservable::estaDisponible).count();
    }

    public Reservable buscarPerNom(String nom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("El nom de cerca és obligatori");
        }
        return recursos.stream()
                .filter(r -> r.getNom().equalsIgnoreCase(nom))
                .findFirst()
                .orElse(null);
    }

    /**
     * TODO RA4: aquest mètode funciona, però està fet expressament de manera poc eficient.
     * Cal optimitzar-lo utilitzant eines adequades del llenguatge Java.
     */
     public List<Reservable> obtenirRecursosOrdenatsPerNom() {
        // 1. Creem la còpia de la llista original
        List<Reservable> copia = new ArrayList<>(recursos);

        // 2. Ordenem utilitzant l'algorisme optimitzat
        copia.sort(Comparator.comparing(
                Reservable::getNom,
                String.CASE_INSENSITIVE_ORDER
        ));

        return copia;
    }

    /**
     * TODO RA4: aquest mètode concatena Strings dins d'un bucle.
     * Cal optimitzar-lo sense canviar el resultat retornat.
     */
    public String generarInformeRecursos() {
        String informe = "";

        for (Reservable recurs : recursos) {
            informe = informe + recurs.getNom() + " - " + recurs.getTipus() + " - "
                    + (recurs.estaDisponible() ? "Disponible" : "Reservat") + System.lineSeparator();
        }

        return informe;
    }
}
