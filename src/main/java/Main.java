import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    // Es static porque pertenece a toda la clase y final porque no se va a modificar
    static final java.sql.Connection con = DataBaseConnection.getConnection();
    public static void main(String[] args) throws SQLException {
        // No hace nada, de momento.
        // En cada método que creemos, usaremos la variable `con`
        try {

            Empleados.imprimirEmpleados();
            Empleados.actualizarEmpleados();
            Empleados.imprimirEmpleados();
        } catch (SQLException e){
            System.out.println("Se ha producido un error: " + e.getMessage());
        }



    }




}

