package menuPrincipal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conexión {

    Connection conexion;

    public conexión() throws SQLException {

        try {
            Class.forName("com.mysql.jdbc.Driver");
            conexion = DriverManager.getConnection("jdbc:mysql://localhost/sistemaparqueadero", "root", "");
        } catch (ClassNotFoundException ex) {

            JOptionPane.showMessageDialog(null, "no se encontro la base de datos");

        }

    }

}
