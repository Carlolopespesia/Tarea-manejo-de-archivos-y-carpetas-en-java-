import java.io.FileWriter;
import java.io.IOException;

public class Main3 {

    public static void main(String[] args) {
        // 1. Define el nombre del archivo
        String nombreArchivo = "datos_cvs_separados_por_punto_y_coma.txt";

        // 2. Prepara la cadena de datos con el formato CSV (punto y coma)
        // Encabezado
        String encabezado = "Nombre;Apellido;Edad;Ciudad\n";
        // Registros de datos
        String linea1 = "Juan;Pérez;30;Madrid\n";
        String linea2 = "Ana;García;25;Barcelona\n";
        String linea3 = "Luis;Martínez;45;Valencia\n";
        String linea4 = "AAAAAAAAAAAAA;BBBBBBBBB;CCCCCCC;FFFFFFFFFFFF\n";

        // Concatena todos los datos
        String datos = encabezado + linea1 + linea2 + linea3 + linea4;

        // 3. Escribe los datos en el archivo usando un bloque try-with-resources
        try (FileWriter escritor = new FileWriter(nombreArchivo)) {
            // Escribe la cadena completa en el archivo
            escritor.write(datos);

            System.out.println("✅ Archivo creado y escrito exitosamente:");
            System.out.println("   - Nombre del archivo: " + nombreArchivo);
            System.out.println("   - Contenido:");
            System.out.println("----------------------------------------");
            System.out.print(datos);
            System.out.println("----------------------------------------");

        } catch (IOException e) {
            // Maneja cualquier error de entrada/salida
            System.err.println("❌ Ocurrió un error al escribir en el archivo: " + e.getMessage());
        }
    }
}