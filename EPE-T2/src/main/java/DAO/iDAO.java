package DAO;

import java.sql.SQLException;
import java.util.List;

public interface iDAO<T> {

    List<T> listar() throws Exception;
    void guardar(T entidad) throws Exception;
    void actualizar(String nuevoGenero, String viejoGenero) throws SQLException;
    long contar() throws SQLException;
}
