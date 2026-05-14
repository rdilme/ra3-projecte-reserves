package cat.inspla.ra3.reserves;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AulaTest {

    @Test
    void crearAulaCorrecta() {
        Aula aula = new Aula("Aula 101", 30);

        assertEquals("Aula 101", aula.getNom());
        assertEquals(30, aula.getCapacitat());
        assertTrue(aula.estaDisponible());
        assertEquals(TipusRecurs.AULA, aula.getTipus());
    }

    @Test
    void calcularCostReservaAmbHoresValides() {
        Aula aula = new Aula("Aula 102", 25);

        double resultat = aula.calcularCostReserva(2);

        assertEquals(24.0, resultat);
    }

    @Test
    void crearAulaAmbCapacitatZeroDonaError() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Aula("Aula 103", 0);
        });
    }

    @Test
    void crearAulaAmbNomBuitDonaError() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Aula("", 20);
        });
    }

    @Test
    void reservarAulaCanviaDisponibilitat() {
        Aula aula = new Aula("Aula 104", 20);

        aula.reservar();

        assertFalse(aula.estaDisponible());
    }

    @Test
    void reservarAulaJaReservadaDonaError() {
        Aula aula = new Aula("Aula 105", 20);

        aula.reservar();

        assertThrows(IllegalStateException.class, () -> {
            aula.reservar();
        });
    }

    @Test
    void alliberarAulaTornaAEstarDisponible() {
        Aula aula = new Aula("Aula 106", 20);

        aula.reservar();
        aula.alliberar();

        assertTrue(aula.estaDisponible());
    }
}
