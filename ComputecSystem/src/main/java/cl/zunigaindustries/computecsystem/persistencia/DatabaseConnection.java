
package cl.zunigaindustries.computecsystem.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // CREO LA INSTANCIA ÚNICA CON EL PATRÓN DE DISEÑO SINGLETON
    private static DatabaseConnection instance;
    private Connection connection;

    // AQUÍ COLOCO LOS DATOS DE CONEXIÓN A MI BASE DE DATOS
    private final String URL = "jdbc:mysql://localhost:3306/Computec";
    private final String USER = "root";
    private final String PASSWORD = "Ceci16112010";

    // AQUÍ SE CREA UN CONSTRUCTOR PRIVADO PARA QUE NADIE PUEDA CREAR OTRA INSTANCIA
    private DatabaseConnection() {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión establecida correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar a la base de datos: " + e.getMessage());
        }
    }

    // AQUÍ SE CREA UN MÉTODO ESTÁTICO QUE DEVOLVERÁ LA ÚNICA INSTANCIA
    public static DatabaseConnection getInstance() {
         try {
            if (instance == null || instance.getConnection().isClosed()) {
                instance = new DatabaseConnection();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return instance;
    }

    // AQUÍ NOS RETORNA EL OBJETO CONNECTION PARA USARLO EN OTRAS CLASES
    public Connection getConnection() {
        return connection;
    }
}

