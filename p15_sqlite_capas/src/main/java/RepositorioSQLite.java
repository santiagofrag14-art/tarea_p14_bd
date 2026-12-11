import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// Se encarga exclusivamente de las operaciones con la base de datos SQLite
public class RepositorioSQLite {
    private final String urlConexion;

    public RepositorioSQLite(String nombreArchivoDb) {
        this.urlConexion = "jdbc:sqlite:" + nombreArchivoDb;
    }

    // Crea la tabla si aún no existe
    public void inicializarTabla() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS registros ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "numero INTEGER, "
                + "texto TEXT,"
                + "cantidad INTEGER,"
                + "edad INTEGER,"
                + "cantidades INTEGER"
                + ")";

        try (Connection conn = DriverManager.getConnection(urlConexion);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    // Inserta un objeto Registro en la tabla
    public void guardar(Registro registro) throws SQLException {
        String sql = "INSERT INTO registros (numero, texto, cantidad, edad, cantidades) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(urlConexion);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, registro.getNumero());
            pstmt.setString(2, registro.getTexto());
            pstmt.setInt(3, registro.getCantidad());
            pstmt.setInt(4, registro.getEdad());
            pstmt.setInt(5, registro.getCantidades());
            pstmt.executeUpdate();
        }
    }

    // Consulta todos los registros guardados y los devuelve como una lista
    public List<Registro> listarTodos() throws SQLException {
        String sql = "SELECT id, numero, texto, cantidad, edad, cantidades FROM registros";
        List<Registro> lista = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(urlConexion);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Registro r = new Registro(
                        rs.getInt("id"),
                        rs.getInt("numero"),
                        rs.getString("texto"),
                        rs.getInt("cantidad"),
                        rs.getInt("Edad"),
                        rs.getInt("Cantidades")

                        );
                lista.add(r);
            }
        }
        return lista;
    }
}