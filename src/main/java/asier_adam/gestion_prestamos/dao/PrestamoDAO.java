package asier_adam.gestion_prestamos.dao;

import asier_adam.gestion_prestamos.model.Material;
import asier_adam.gestion_prestamos.model.Prestamo;

public interface PrestamoDAO {

    public boolean registrarMaterial(Material material);

    public Prestamo prestar(int materialId, String solicitante, int dias);;

    
}