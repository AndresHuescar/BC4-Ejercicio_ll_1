import java.sql.*;
import java.util.Scanner;

public class VueltaCiclista {

    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String user = "RIBERA";
        String password = "ribera";

        Connection con = null;
        Scanner sc = new Scanner(System.in);

        try {
            //1. conexión base de datos
            con = DriverManager.getConnection(url, user, password);
            System.out.println("cconectado a la base de datos");

            //2. mostrar todos los ciclistas
            System.out.println("\n--- TODOS LOS CICLISTAS ---");

            String sql = "SELECT c.id_ciclista, c.nombre, c.nacionalidad, c.edad, e.nombre " +
                    "FROM ciclista c JOIN equipo e ON c.id_equipo = e.id_equipo";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " - " +
                                rs.getString(2) + " - " +
                                rs.getString(3) + " - " +
                                rs.getInt(4) + " - " +
                                rs.getString(5)
                );
            }

            // 3. Filtrar por país del equipo
            System.out.print("\nIntroduce el país del equipo: ");
            String pais = sc.nextLine();

            String consultaFiltrada = "SELECT c.id_ciclista, c.nombre, c.nacionalidad, c.edad, e.nombre " +
                    "FROM ciclista c JOIN equipo e ON c.id_equipo = e.id_equipo " +
                    "WHERE c.nacionalidad = ?";

            PreparedStatement ps = con.prepareStatement(consultaFiltrada);
            ps.setString(1, pais);

            ResultSet rs2 = ps.executeQuery();

            System.out.println("\n--- CICLISTAS DEL PAÍS: " + pais + " ---");

            while (rs2.next()) {
                System.out.println(
                        rs2.getInt(1) + " - " +
                                rs2.getString(2) + " - " +
                                rs2.getString(3) + " - " +
                                rs2.getInt(4) + " - " +
                                rs2.getString(5)
                );
            }

            // Cerrar recursos
            rs.close();
            rs2.close();
            st.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
    }
}