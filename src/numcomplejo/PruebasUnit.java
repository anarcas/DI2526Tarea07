package numcomplejo;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Gestiona la ejecución de pruebas manuales y guarda los resultados en un fichero.
 * 
 * @author Antonio Naranjo Castillo
 * @version 1.0
 * @since 03/05/2026
 */
public class PruebasUnit {

    /**
     * Arranca la aplicación, realiza los cálculos y muestra los resultados.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {

        // Crea el objeto para hacer operaciones y los números de prueba
        NumComplejo numcomplejo = new NumComplejo();
        NumComplejo c1 = new NumComplejo(3.0, 2.0);
        NumComplejo c2 = new NumComplejo(-1.0, 2.0);
        NumComplejo cCero = new NumComplejo(0.0, 0.0);
        
        // Prepara un almacén de texto para guardar todo el informe antes de escribirlo
        StringBuilder sb = new StringBuilder();
              
        sb.append("-------------------------------\n");
        sb.append("PRUEBAS UNITARIAS CON JUNIT\n");
        sb.append("-------------------------------\n\n");
        

        // Suma
        sb.append("--------------------------------------------------------------------------------------\n");
        sb.append(String.format("Suma: numcomplejo.sumarComplejos(%s, %s) >>> (%s)+(%s)\n",
                c1.toString(),
                c2.toString(),
                c1.toString(),
                c2.toString()));
        sb.append("--------------------------------------------------------------------------------------\n");
        sb.append(numcomplejo.sumarComplejos(c1, c2));
        sb.append("\n");
        

        // Resta
        sb.append("--------------------------------------------------------------------------------------\n");
        sb.append(String.format("Resta: numcomplejo.restarComplejos(%s, %s) >>> (%s)-(%s)\n",
                c1.toString(),
                c2.toString(),
                c1.toString(),
                c2.toString()));
        sb.append("--------------------------------------------------------------------------------------\n");
        sb.append(numcomplejo.restarComplejos(c1, c2));
        sb.append("\n");

        // Multiplicación
        sb.append("-----------------------------------------------------------------------------------------------------\n");
        sb.append(String.format("Multiplicación: numcomplejo.multiplicarComplejos(%s, %s) >>> (%s)*(%s)\n",
                c1.toString(),
                c2.toString(),
                c1.toString(),
                c2.toString()));
        sb.append("-----------------------------------------------------------------------------------------------------\n");
        sb.append(numcomplejo.multiplicarComplejos(c1, c2));
        sb.append("\n");

        // División
        sb.append("-------------------------------------------------------------------------------------------\n");
        sb.append(String.format("División: numcomplejo.dividirComplejos(%s, %s) >>> (%s)/(%s)\n",
                c1.toString(),
                c2.toString(),
                c1.toString(),
                c2.toString()));
        sb.append("-------------------------------------------------------------------------------------------\n");
        sb.append(numcomplejo.dividirComplejos(c1, c2));
        sb.append("\n");

        // División (Indeterminado)
        sb.append("---------------------------------------------------------------------------------------------------------\n");
        sb.append(String.format("División (Indeterminado): numcomplejo.dividirComplejos(%s, %s) >>> (%s)/(%s)\n",
                c1.toString(),
                cCero.toString(),
                c1.toString(),
                cCero.toString()));
        sb.append("---------------------------------------------------------------------------------------------------------\n");

        try {
            numcomplejo.dividirComplejos(c1, cCero);
        } catch (ArithmeticException e) {
            sb.append("\n");
            sb.append("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");
            sb.append("Ha ocurrido una excepción aritmética: ").append(e.getMessage()).append("\n");
            sb.append("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");
        }
        
        // Muestra todo el texto acumulado por consola
        System.out.print(sb.toString());

        // Guarda toda la información acumulada en el archivo externo
        escribirArchivo("pruebas.txt", sb.toString());
    }

    
    /**
     * Guarda el texto recibido en un fichero físico. Si el fichero ya existe, borra lo anterior.
     * 
     * @param nombreArchivo Es el nombre del fichero que se va a crear.
     * @param contenido Es el texto que se quiere grabar dentro.
     */
    public static void escribirArchivo(String nombreArchivo, String contenido) {
        // Abre el archivo y asegura que se cierre solo al terminar, incluso si hay fallos
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            
            // Graba los datos en el disco
            bw.write(contenido);
            System.out.println("\n>>> Archivo '" + nombreArchivo + "' generado correctamente.");

        } catch (IOException e) {
            // Informa si ha surgido algún problema técnico al escribir en el disco
            System.err.println("Error al procesar el archivo: " + e.getMessage());
        }
    }
    
}
