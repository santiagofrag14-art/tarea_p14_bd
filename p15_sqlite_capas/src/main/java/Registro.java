// Representa un registro con un número entero y una cadena de texto
public class Registro {
    private final int id;
    private final int numero;
    private final String texto;
    private final int cantidad;
    private final int edad;
    private final int cantidades;

    // Constructor para crear un registro nuevo antes de guardarlo
    public Registro(int numero, String texto, int  cantidad, int edad, int cantidades) {
        this.id = 0;
        this.numero = numero;
        this.texto = texto;
        this.cantidad = cantidad;
        this.edad = edad;
        this.cantidades = cantidades;
    }

    // Constructor para reconstruir un registro ya guardado en la BD (con id)
    public Registro(int id, int numero, String texto, int cantidad, int edad, int cantidades) {
        this.id = id;
        this.numero = numero;
        this.texto = texto;
        this.cantidad = cantidad;
        this.edad = edad;
        this.cantidades = cantidades;
    }

    public int getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public String getTexto() {
        return texto;
    }

    public int getCantidad(){return cantidad;}

    public int getEdad(){return  edad;}

    public int getCantidades(){return  cantidades;}

    @Override
    public String toString() {
        return "ID: " + id + " | Número: " + numero + " | Texto: " + texto + " | Cantidad: " + cantidad + " | Edad: " + edad + "| Cantidades: " + cantidades;
    }
}