package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServeiReservesTest {

    @Test
    void afegirRecursIncrementaLlista() {
        ServeiReserves servei = new ServeiReserves();
        Aula aula = new Aula("Aula 1", 30);

        servei.afegirRecurs(aula);

        assertEquals(1, servei.getRecursos().size());
        assertEquals(aula, servei.getRecursos().get(0));
    }

    @Test
    void afegirRecursNullDonaError() {
        ServeiReserves servei = new ServeiReserves();

        assertThrows(IllegalArgumentException.class, () -> {
            servei.afegirRecurs(null);
        });
    }

    @Test
    void calcularCostTotalAmbDiversosRecursos() {
        ServeiReserves servei = new ServeiReserves();

        servei.afegirRecurs(new Aula("Aula 1", 30));
        servei.afegirRecurs(new Laboratori("Laboratori 1", 20, false));
        servei.afegirRecurs(new Equipament("Projector", 2));

        double resultat = servei.calcularCostTotal(2);

        assertEquals(78.0, resultat);
    }

    @Test
    void calcularCostTotalAmbHoresNegativesDonaError() {
        ServeiReserves servei = new ServeiReserves();

        servei.afegirRecurs(new Aula("Aula 1", 30));

        assertThrows(IllegalArgumentException.class, () -> {
            servei.calcularCostTotal(-1);
        });
    }

    @Test
    void buscarPerNomRetornaRecursCorrecte() {
        ServeiReserves servei = new ServeiReserves();

        Aula aula = new Aula("Aula Gran", 40);
        Equipament equipament = new Equipament("Projector", 3);

        servei.afegirRecurs(aula);
        servei.afegirRecurs(equipament);

        Reservable resultat = servei.buscarPerNom("Projector");

        assertNotNull(resultat);
        assertEquals("Projector", resultat.getNom());
        assertEquals(TipusRecurs.EQUIPAMENT, resultat.getTipus());
    }

    @Test
    void buscarPerNomIgnoraMajusculesIMinuscules() {
        ServeiReserves servei = new ServeiReserves();

        servei.afegirRecurs(new Aula("Aula Gran", 40));

        Reservable resultat = servei.buscarPerNom("aula gran");

        assertNotNull(resultat);
        assertEquals("Aula Gran", resultat.getNom());
    }

    @Test
    void buscarPerNomInexistentRetornaNull() {
        ServeiReserves servei = new ServeiReserves();

        servei.afegirRecurs(new Aula("Aula Gran", 40));

        Reservable resultat = servei.buscarPerNom("No Existeix");

        assertNull(resultat);
    }

    @Test
    void buscarPerNomBuitDonaError() {
        ServeiReserves servei = new ServeiReserves();

        assertThrows(IllegalArgumentException.class, () -> {
            servei.buscarPerNom("");
        });
    }

    @Test
    void comptarDisponiblesRetornaNombreCorrecte() {
        ServeiReserves servei = new ServeiReserves();

        Aula aula = new Aula("Aula 1", 30);
        Equipament projector = new Equipament("Projector", 2);
        Laboratori laboratori = new Laboratori("Laboratori 1", 20, true);

        servei.afegirRecurs(aula);
        servei.afegirRecurs(projector);
        servei.afegirRecurs(laboratori);

        projector.reservar();

        assertEquals(2, servei.comptarDisponibles());
    }

    @Test
    void getRecursosNoPermetModificarLaLlista() {
        ServeiReserves servei = new ServeiReserves();

        servei.afegirRecurs(new Aula("Aula 1", 30));

        List<Reservable> recursos = servei.getRecursos();

        assertThrows(UnsupportedOperationException.class, () -> {
            recursos.add(new Aula("Aula 2", 20));
        });
    }
}