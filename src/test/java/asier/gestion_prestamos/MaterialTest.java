package asier.gestion_prestamos;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import asier.gestion_prestamos.model.Material;

class MaterialTest {

    @Test
    void constructorConParametrosAsignaNombreYStock() {
        Material material = new Material("Portátil", 5);

        assertEquals("Portátil", material.getNombre());
        assertEquals(6, material.getStock());
    }

    @Test
    void settersActualizanLosValores() {
        Material material = new Material();
        material.setId(3);
        material.setNombre("Proyector");
        material.setStock(2);

        assertEquals(3, material.getId());
        assertEquals("Proyector", material.getNombre());
        assertEquals(2, material.getStock());
    }

    @Test
    void toStringMuestraIdNombreYStock() {
        Material material = new Material("Cable HDMI", 10);
        material.setId(7);

        assertEquals("#7 Cable HDMI (stock: 10)", material.toString());
    }
}
