package cat.inspla.ra3.reserves;

/**
 * Representa una aula com a recurs reservable dins del sistema.
 * <p>
 * Aquesta classe implementa l'interfície {@link Reservable} i s'encarrega de gestionar
 * les dades d'una aula (nom i capacitat), el seu estat d'ocupació (disponible o reservada)
 * i el càlcul del cost associat al seu ús segons les hores de reserva.
 * </p>
 * * @author El teu nom / Institut Pla de l'Estany
 * @version 1.0
 */
public class Aula implements Reservable {

    /** El nom identificatiu de l'aula. */
    private final String nom;

    /** La capacitat màxima de persones que pot acollir l'aula. */
    private final int capacitat;

    /** Indica si l'aula està lliure per ser reservada. */
    private boolean disponible;

    /**
     * Inicialitza una nova instància de la classe Aula amb un nom i una capacitat concrets.
     * Al moment de la creació, l'aula es troba disponible per defecte.
     *
     * @param nom       El nom o codi identificatiu de l'aula. No pot ser nul ni estar buit.
     * @param capacitat El nombre màxim d'assistents. Ha de ser un valor estrictament positiu.
     * @throws IllegalArgumentException Si el nom és nul, buit o només conté espais en blanc,
     * o bé si la capacitat és menor o igual a zero.
     */
    public Aula(String nom, int capacitat) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("El nom de l'aula és obligatori");
        }
        if (capacitat <= 0) {
            throw new IllegalArgumentException("La capacitat ha de ser positiva");
        }
        this.nom = nom;
        this.capacitat = capacitat;
        this.disponible = true;
    }

    /**
     * @return El nom de l'aula.
     */
    @Override
    public String getNom() { return nom; }

    /**
     * @return El tipus de recurs, que en aquest cas sempre és {@link TipusRecurs#AULA}.
     */
    @Override
    public TipusRecurs getTipus() { return TipusRecurs.AULA; }

    /**
     * @return La capacitat de l'aula.
     */
    @Override
    public int getCapacitat() { return capacitat; }

    /**
     * @return {@code true} si l'aula es pot reservar; {@code false} si ja està ocupada.
     */
    @Override
    public boolean estaDisponible() { return disponible; }

    /**
     * Realitza la reserva de l'aula canviant el seu estat a no disponible.
     *
     * @throws IllegalStateException Si l'aula ja es troba reservada actualment i no es pot tornar a ocupar.
     */
    @Override
    public void reservar() {
        if (!disponible) {
            throw new IllegalStateException("El recurs ja està reservat");
        }
        disponible = false;
    }

    /**
     * Allibera l'aula, fent que torni a estar disponible per a futures reserves.
     */
    @Override
    public void alliberar() { disponible = true; }

    /**
     * Calcula el cost total de la reserva en funció de la durada.
     * El preu s'estableix a una tarifa fixa de 12.0 unitats monetàries per hora.
     *
     * @param hores El nombre d'hores que durarà la reserva. Ha de ser un valor positiu.
     * @return El cost total calculat de la reserva (hores multiplicades per 12.0).
     * @throws IllegalArgumentException Si el nombre d'hores especificat és menor o igual a zero.
     */
    @Override
    public double calcularCostReserva(int hores) {
        validarHores(hores);
        return hores * 12.0;
    }

    /**
     * Valida que el nombre d'hores introduït sigui correcte per realitzar operacions.
     *
     * @param hores El nombre d'hores a validar.
     * @throws IllegalArgumentException Si les hores són iguals o inferiors a zero.
     */
    protected void validarHores(int hores) {
        if (hores <= 0) {
            throw new IllegalArgumentException("Les hores han de ser positives");
        }
    }
}