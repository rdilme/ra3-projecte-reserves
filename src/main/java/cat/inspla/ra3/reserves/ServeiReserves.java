package cat.inspla.ra3.reserves;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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
        return recursos.stream()
                .filter(Reservable::estaDisponible)
                .count();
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
     * Retorna una còpia de la llista de recursos ordenada alfabèticament pel nom.
     *
     * Aquest mètode no modifica la llista original de recursos.
     *
     * @return llista de recursos ordenada pel nom
     */
    public List<Reservable> obtenirRecursosOrdenatsPerNom() {
        List<Reservable> copia = new ArrayList<>(recursos);
        copia.sort(Comparator.comparing(Reservable::getNom, String.CASE_INSENSITIVE_ORDER));
        return copia;
    }

    /**
     * Genera un informe de tots els recursos del servei.
     *
     * Cada línia de l'informe conté el nom del recurs, el tipus i el seu estat
     * de disponibilitat.
     *
     * @return informe dels recursos en format text
     */
    public String generarInformeRecursos() {
        StringBuilder informe = new StringBuilder();

        for (Reservable recurs : recursos) {
            informe.append(recurs.getNom())
                    .append(" - ")
                    .append(recurs.getTipus())
                    .append(" - ")
                    .append(recurs.estaDisponible() ? "Disponible" : "Reservat")
                    .append(System.lineSeparator());
        }

        return informe.toString();
    }
}
