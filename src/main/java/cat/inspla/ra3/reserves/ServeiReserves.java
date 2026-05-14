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
    /**
     * Genera un informe detallat amb l'estat de tots els recursos.
     * Utilitza StringBuilder per optimitzar la gestió de memòria en el bucle.
     *
     * @return Una cadena de text amb el nom, tipus i disponibilitat de cada recurs.
     */
    public String generarInformeRecursos() {
        // Escollim StringBuilder en lloc de String per evitar la creació massiva
        // d'objectes a la memòria (String immutabilitat) durant les iteracions.
        StringBuilder informe = new StringBuilder();

        for (Reservable recurs : recursos) {
            // Determinem l'estat de disponibilitat de manera clara
            String estat = recurs.estaDisponible() ? "Disponible" : "Reservat";

            // Afegim les dades del recurs a l'informe en una sola línia per eficiència
            informe.append(recurs.getNom())
                    .append(" - ")
                    .append(recurs.getTipus())
                    .append(" - ")
                    .append(estat)
                    .append(System.lineSeparator());
        }

        // Convertim el constructor de text al String final
        return informe.toString();
    }
}
