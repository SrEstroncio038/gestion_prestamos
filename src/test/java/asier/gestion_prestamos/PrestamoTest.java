package asier.gestion_prestamos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import asier.gestion_prestamos.model.Prestamo;

class PrestamoTest {

    @Test
    void fechaLimiteSeCalculaSumandoLosDiasAlPrestamo() {
        LocalDate hoy = LocalDate.of(2026, 12, 9);
        Prestamo prestamo = new Prestamo();
        prestamo.setFechaPrestamo(hoy);
        prestamo.setFechaLimite(hoy.plusDays(7));

        assertEquals(LocalDate.of(2026, 12, 16), prestamo.getFechaLimite());
    }

    @Test
    void unPrestamoNuevoNoTieneFechaDeDevolucion() {
        assertNull(new Prestamo().getFechaDevolucion());
    }

    @Test
    void toStringResumeElPrestamo() {
        Prestamo prestamo = new Prestamo();
        prestamo.setId(1);
        prestamo.setMaterialNombre("Portátil");
        prestamo.setSolicitante("Ana");
        prestamo.setFechaLimite(LocalDate.of(2026, 12, 16));

        assertEquals("#1 Portátil -> Ana (hasta 2026-12-16)", prestamo.toString());
    }
}
