package reservas;

import org.junit.Test;
import java.time.LocalDateTime;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class CancelarTest {

    @Test
    public void cancelarConUnaHoraDeAnticipacionLiberaElLaboratorioYElLimite() {
        // Verifica: CA-06
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 9, 0);
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);
        servicio.reservar("ana", "LAB-2", inicio, 1);

        servicio.cancelar(reserva.getId(), "ana", LocalDateTime.of(2026, 12, 10, 8, 0));

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("ana").size());
        servicio.reservar("ana", "LAB-3", inicio, 1);
        assertEquals(2, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarConMenosDeUnaHoraDeAnticipacionSeRechaza() {
        // Verifica: CA-07
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 9, 0);
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(reserva.getId(), "ana",
                        LocalDateTime.of(2026, 12, 10, 8, 1)));

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación.", e.getMessage());
    }

    @Test
    public void cancelarReservaDeOtraPersonaSeRechaza() {
        // Verifica: CA-08
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 9, 0);
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(reserva.getId(), "luis",
                        LocalDateTime.of(2026, 12, 10, 7, 0)));

        assertEquals("Solo quien hizo la reserva puede cancelarla", e.getMessage());
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        ServicioReservas servicio = new ServicioReservas();

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", LocalDateTime.of(2026, 12, 10, 7, 0)));

        assertEquals("La reserva no existe.", e.getMessage());
    }
}
