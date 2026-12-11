import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

// Coordina la lectura por consola y el guardado/consulta en SQLite
public class Main {

    public static void main(String[] args) {
        RepositorioSQLite repo = new RepositorioSQLite("p15_registros.db");

        try (Scanner teclado = new Scanner(System.in)) {
            LectorConsola lector = new LectorConsola(teclado);

            // 1. Asegura que la tabla exista
            repo.inicializarTabla();

            // 2. Pide los dos datos al usuario
            Registro nuevoRegistro = lector.pedirRegistro();

            // 3. Guarda el registro en SQLite
            repo.guardar(nuevoRegistro);
            System.out.println("\nRegistro guardado correctamente.");

            // 4. Consulta y muestra todos los registros almacenados
            List<Registro> registros = repo.listarTodos();
            System.out.println("\n--- Registros en la base de datos ---");
            for (Registro r : registros) {
                System.out.println(r);
            }

        } catch (SQLException e) {
            System.out.println("Error de SQLite: " + e.getMessage());
        }
    }
}