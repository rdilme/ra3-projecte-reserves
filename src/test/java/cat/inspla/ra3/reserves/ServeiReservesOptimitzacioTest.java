package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServeiReservesOptimitzacioTest {

    @Test
    void recursosOrdenatsPerNomRetornaCopiaOrdenada() {
        ServeiReserves servei = new ServeiReserves();

        servei.afegirRecurs(new Aula("Zoo", 20));
        servei.afegirRecurs(new Aula("Biblioteca", 20));
        servei.afegirRecurs(new Aula("Aula Magna", 20));

        List<Reservable> resultat = servei.obtenirRecursosOrdenatsPerNom();

        assertEquals("Aula Magna", resultat.get(0).getNom());
        assertEquals("Biblioteca", resultat.get(1).getNom());
        assertEquals("Zoo", resultat.get(2).getNom());
    }

    @Test
    void recursosOrdenatsPerNomNoModificaOrdreOriginal() {
        ServeiReserves servei = new ServeiReserves();

        servei.afegirRecurs(new Aula("Zoo", 20));
        servei.afegirRecurs(new Aula("Biblioteca", 20));
        servei.afegirRecurs(new Aula("Aula Magna", 20));

        servei.obtenirRecursosOrdenatsPerNom();

        assertEquals("Zoo", servei.getRecursos().get(0).getNom());
        assertEquals("Biblioteca", servei.getRecursos().get(1).getNom());
        assertEquals("Aula Magna", servei.getRecursos().get(2).getNom());
    }

    @Test
    void generarInformeInclouNomTipusIEstat() {
        ServeiReserves servei = new ServeiReserves();

        Aula aula = new Aula("Aula 1", 30);
        Laboratori laboratori = new Laboratori("Laboratori 1", 20, true);
        Equipament projector = new Equipament("Projector", 2);

        servei.afegirRecurs(aula);
        servei.afegirRecurs(laboratori);
        servei.afegirRecurs(projector);

        laboratori.reservar();

        String informe = servei.generarInformeRecursos();

        assertTrue(informe.contains("Aula 1 - AULA - Disponible"));
        assertTrue(informe.contains("Laboratori 1 - LABORATORI - Reservat"));
        assertTrue(informe.contains("Projector - EQUIPAMENT - Disponible"));
    }
}