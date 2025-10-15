import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.nio.file.Files;

public class Main4 {

    public static void main(String[] args) {

        // 1. Declarar la variable en el ámbito del método main
        String textoModificado = ""; // <-- ¡SOLUCIÓN!

        String nombreArchivo = "datos_cvs_separados_por_punto_y_coma.txt";
        StringBuilder contenidoOriginal = new StringBuilder();

        // Bloque de Lectura y Modificación
        try (BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            while ((linea = lector.readLine()) != null) {
                contenidoOriginal.append(linea).append("\n");
            }

            String textoOriginal = contenidoOriginal.toString();

            // 2. Inicializar la variable (SIN la palabra 'String')
            textoModificado = textoOriginal.replace(";", "|");

            // 3. Muestra los resultados
            System.out.println("✅ Lectura y Reemplazo de Datos Exitoso");
            // ... resto de las impresiones ...
            System.out.print(textoModificado);
            System.out.println("------------------------------------------------");

        } catch (IOException e) {
            // ... manejo de error ...
            System.err.println("Detalles del error: " + e.getMessage());
        }

        // Bloque de Escritura (¡Ahora textoModificado es visible aquí!)
        try (FileWriter escritorNuevo = new FileWriter("datos_modificados.txt")) {
            escritorNuevo.write(textoModificado);
            System.out.println("\nGuardado en: datos_modificados.txt");
        } catch (IOException e) {
            System.err.println("❌ Error al escribir el nuevo archivo: " + e.getMessage());
        }
    }
}