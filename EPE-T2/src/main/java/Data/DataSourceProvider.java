package Data;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;

public class DataSourceProvider {
    private static DataSource ds;

    public static DataSource get() {
        if (ds == null) {
            MysqlDataSource mds = new MysqlDataSource();
            mds.setURL("jdbc:mysql://localhost:3306/db_peliculas");
            mds.setUser("root");
            mds.setPassword("root");
            ds = mds;
        }
        return ds;
    }  //metodo para conexctarme a la base de datos con mi usuario y contraseña de la misma.
}