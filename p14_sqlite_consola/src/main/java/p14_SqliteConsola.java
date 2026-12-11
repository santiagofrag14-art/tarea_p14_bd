import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

// Pide dos datos al usuario y los guarda en una tabla de datos
public class p14_SqliteConsola {

    public static void main(String[] args) {
        // Cadena de conexión JDBC hacia SQLite; crea el archivo en la raíz del proyecto si no existe
        String url = "jdbc:sqlite:p14_registros.db";

        //------------------------
        // en esta parte solo se crean las sentencias, no se ejecutan
        //------------------------
        // Sentencia SQL para crear la tabla solo si aún no existe
        String sqlCrearTabla = "CREATE TABLE IF NOT EXISTS registros ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "numero INTEGER, "
                + "texto TEXT, "
                + "cantidad INTEGER, "
                + "edad INTEGER, "
                + "cantidades INTEGER"
                + ")";

        // Sentencia SQL parametrizada para insertar un número y un texto
        String sqlInsertar = "INSERT INTO registros (numero, texto, cantidad, edad, cantidades) VALUES (?, ?, ?, ?, ?)";

        // Sentencia SQL para consultar todos los registros guardados
        String sqlConsultar = "SELECT id, numero, texto, cantidad, edad, cantidades FROM registros";
        //------------------------

        // try-with-resources para Scanner, Connection y Statement: se cierran solos al terminar
        try (Scanner teclado = new Scanner(System.in);
             Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // 1. Crear la tabla si no existe
            stmt.execute(sqlCrearTabla);

            // 2. Pedir los datos al usuario desde la consola
            System.out.print("Ingresa un número entero: ");
            // Validamos que el usuario escriba un entero válido
            while (!teclado.hasNextInt()) {
                System.out.print("Entrada no válida. Ingresa un número entero: ");
                teclado.next(); // Descarta la entrada incorrecta
            }
            int numero = teclado.nextInt();

            // Limpia el salto de línea pendiente después de nextInt() para que nextLine() lea bien
            teclado.nextLine();

            System.out.print("Ingresa un texto (String): ");
            String texto = teclado.nextLine();

            System.out.println("Ingresa una cantidad (Int): ");
            int cantidad = teclado.nextInt();

            System.out.println("Ingresa una edad (Int): ");
            int edad = teclado.nextInt();

            System.out.println("Ingresa unas cantidades (Int): ");
            int cantidades = teclado.nextInt();

            // 3. Insertar en SQLite los valores capturados por consola
            try (PreparedStatement pstmt = conn.prepareStatement(sqlInsertar)) {
                pstmt.setInt(1, numero);     // Reemplaza el primer '?' por el número
                pstmt.setString(2, texto);   // Reemplaza el segundo '?' por el texto
                pstmt.setInt(3, cantidad);
                pstmt.setInt(4, edad);
                pstmt.setInt(5, cantidades);
                pstmt.executeUpdate();       // Ejecuta el INSERT en la base de datos
                System.out.println("\nRegistro guardado correctamente en p14_registros.db.");
            }

            //------------------------
            // 4. Consultar y mostrar en la consola todos los registros almacenados hasta ahora
            //------------------------
            System.out.println("\n--- Registros en la base de datos ---");
            try (ResultSet rs = stmt.executeQuery(sqlConsultar)) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    int numGuardado = rs.getInt("numero");
                    String txtGuardado = rs.getString("texto");
                    int cantGuardado = rs.getInt("cantidad");
                    int edGuardado = rs.getInt("edad");
                    int cantidadesGuardado = rs.getInt("cantidades");
                    System.out.println("ID: " + id + " | Número: " + numGuardado + " | Texto: " + txtGuardado + " | Cantidad: " + cantGuardado + " | Edad: " + edGuardado + " | Cantidades: " + cantidadesGuardado);
                }
            }
            //------------------------

        } catch (SQLException e) {
            System.out.println("Error de base de datos SQLite: " + e.getMessage());
        }
    }
}