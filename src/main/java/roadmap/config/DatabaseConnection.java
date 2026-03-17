package roadmap.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://ep-lively-band-a84vm4jt-pooler.eastus2.azure.neon.tech/neondb?sslmode=require&channelBinding=require";

    private static final String USER = "neondb_owner";

    private static final String PASSWORD = "npg_46QRlWSZGpNE";

    public static  Connection getConnection(){
        Connection connection = null;
        try{
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("conectado exitosamente");
        } catch (SQLException e) {
            System.out.println("error al conectarse: " + e.getMessage());
        }
        return connection;
    }
}
