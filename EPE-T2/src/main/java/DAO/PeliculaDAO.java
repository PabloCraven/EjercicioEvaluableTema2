package DAO;

import Data.DataSourceProvider;
import model.Pelicula;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO implements iDAO<Pelicula>{

    private final DataSource ds = DataSourceProvider.get();

    @Override
    public List<Pelicula> listar() throws SQLException { //metodo para coger los datos de las peliculas de la base de datos.
        List<Pelicula> out = new ArrayList<>();
        String sql = "SELECT * FROM pelicula";

        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelicula pelicula = new Pelicula(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getInt("año"),
                        rs.getString("genero")

                );
                out.add(pelicula);
            }
        }
        return out;
    }
    //metodo que guarda las peliculas ingresadas a la base de datos.

    @Override
    public void guardar(Pelicula pelicula) throws SQLException {
        String sql = "INSERT INTO pelicula (titulo, año,genero) VALUES (?,?,?)";
        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, pelicula.getTitulo());
            ps.setInt(2, pelicula.getAño());
            ps.setString(3, pelicula.getGenero());
            ps.executeUpdate();
        }
    }

    @Override //metodo que actualiza el genero de las peliculas.
    public void actualizar(String nuevoGenero, String viejoGenero) throws SQLException {

        String sql = "UPDATE pelicula SET genero=? WHERE genero=?";

        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(2, nuevoGenero);

            ps.setString(1, viejoGenero);

            ps.executeUpdate();
        }
    }

    @Override
    public long contar() throws SQLException { //metodo que cuenta todas las peliculas que hay en la base de datos.
        String sql = "SELECT COUNT(id) FROM pelicula";
        long total = 0;

        try (Connection cn = ds.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                total = rs.getLong(1);
            }
        }

        return total;
    }
}
