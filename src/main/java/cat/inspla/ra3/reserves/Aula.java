package cat.inspla.ra3.reserves;

/**
 * Representa una aula reservable d'un centre educatiu.
 *
 * Una aula té un nom, una capacitat i un estat de disponibilitat. Aquesta
 * classe permet consultar les dades de l'aula, reservar-la, alliberar-la i
 * calcular el cost d'una reserva.
 */
public class Aula implements Reservable {
    private final String nom;
    private final int capacitat;
    private boolean disponible;

    /**
     * Crea una nova aula amb un nom i una capacitat determinada.
     *
     * @param nom nom de l'aula
     * @param capacitat nombre màxim de persones que pot tenir l'aula
     * @throws IllegalArgumentException si el nom és nul o buit, o si la capacitat no és positiva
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

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public TipusRecurs getTipus() {
        return TipusRecurs.AULA;
    }

    @Override
    public int getCapacitat() {
        return capacitat;
    }

    @Override
    public boolean estaDisponible() {
        return disponible;
    }

    /**
     * Reserva l'aula si està disponible.
     *
     * @throws IllegalStateException si l'aula ja està reservada
     */
    @Override
    public void reservar() {
        if (!disponible) {
            throw new IllegalStateException("El recurs ja està reservat");
        }
        disponible = false;
    }

    @Override
    public void alliberar() {
        disponible = true;
    }

    /**
     * Calcula el cost de reservar l'aula durant un nombre d'hores.
     *
     * @param hores nombre d'hores de la reserva
     * @return cost total de la reserva
     * @throws IllegalArgumentException si les hores no són positives
     */
    @Override
    public double calcularCostReserva(int hores) {
        validarHores(hores);
        return hores * 12.0;
    }

    /**
     * Valida que el nombre d'hores sigui positiu.
     *
     * @param hores nombre d'hores a validar
     * @throws IllegalArgumentException si les hores no són positives
     */
    protected void validarHores(int hores) {
        if (hores <= 0) {
            throw new IllegalArgumentException("Les hores han de ser positives");
        }
    }
}
