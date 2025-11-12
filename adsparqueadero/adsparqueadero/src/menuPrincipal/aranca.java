package menuPrincipal;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class aranca {

    public aranca() {
        cambio cambio = new cambio();
        contraseña contraseña = new contraseña();
        credito credito = new credito();
        menu menu = new menu();
        registrarAdmin2 registrarAdmin2 = new registrarAdmin2();
        registrarAdmin21 admin11 = new registrarAdmin21();
        registrarVehiculo registrarVehiculo = new registrarVehiculo();
        modificarCliente registrarCliente = new modificarCliente();
        retirarVehiculo retirarVehiculo = new retirarVehiculo();

    }

    public static void main(String args[]) {
        int crear = 0;

        try {

            conexión con = new conexión();
            Statement stmt = con.conexion.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM admin");
            rs.first();
            rs.getString(1);
            if (!"".equals(rs.getString(1))) {

                new IniciarSesion1().setVisible(true);

            }

        } catch (SQLException ex) {
            Logger.getLogger(modificarCliente.class.getName()).log(Level.SEVERE, null, ex);
            new registrarAdmin21().setVisible(true);
            try {

                conexión con = new conexión();
                Statement stmt = con.conexion.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM parqueadero");

                stmt.executeUpdate("INSERT INTO parqueadero (espacio)VALUES('" + 10 + "')");

            } catch (SQLException ex1) {
                Logger.getLogger(modificarCliente.class.getName()).log(Level.SEVERE, null, ex1);
                new registrarAdmin21().setVisible(true);

            }

        }

    }

}
