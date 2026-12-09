package asier.gestion_prestamos.dao;

import asier.gestion_prestamos.model.Material;
import asier.gestion_prestamos.model.Prestamo;

public interface PrestamoDAO {

    public boolean registrarMaterial(Material material);

    public Prestamo prestar(int materialId, String solicitante, int dias);;

    
}