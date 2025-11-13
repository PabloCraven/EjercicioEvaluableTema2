import DAO.PeliculaDAO;
import model.Pelicula;

import java.sql.SQLException;

public class main {
    public static void main(String[] args) {
        PeliculaDAO dao = new PeliculaDAO();
        try {
                //pruebas la conexion con la base de datos, si salta conexion ok esta coenctada.
            System.out.println("Conectando...");
            dao.listar();
            System.out.println("Conexión OK.\n");

            //crea una nueva pelicula
            Pelicula nuevo = new Pelicula(1, "Harry potter", 2003, "fantasia");
            dao.guardar(nuevo);
            System.out.println("pelicula agregada.");

            //llama a la funcion listar que muestra en pantalla todas las peliculas en la base de datos.
            dao.listar().forEach(System.out::println);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
        //creo otra pelicula con el genero comedia que posteriormente se va a actualizar su genero.
        Pelicula nuevo = new Pelicula(
                1,
                "Proyect X",
                2000,
                "comedia"

        );
        //creo el genero que quiero cambiar y al que voy a cambiar.
        String generopeliAActualizar = "comedia";
        String nuevogenero = "risa";

        try { //llamo a la funcuion que actualiza el genero.
            dao.actualizar(generopeliAActualizar, nuevogenero);
            System.out.println("Hecho.");
        } catch (Exception e) {
            System.err.println("Error en transacción: " + e.getMessage());
        }

        try {   //llamo a la funcion que cuenta todas las peliculas en total.
            long totalPeliculas = dao.contar();
            System.out.println("Total de películas: " + totalPeliculas);

        } catch (SQLException e) {
            System.err.println("Error al consultar la base de datos: " + e.getMessage());
        }
    }
}
