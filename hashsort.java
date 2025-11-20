import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.LinkedList;

public class hashsort {

    private BufferedReader reader;
    private final int TAM = 10; // tamaño de tabla hash
    private LinkedList<Integer>[] tabla;

    public hashsort() {
        reader = new BufferedReader(new InputStreamReader(System.in));
        tabla = new LinkedList[TAM];
        for (int i = 0; i < TAM; i++) {
            tabla[i] = new LinkedList<>();
        }
    }

    // leer archivo,arreglo de enteros
    public int[] fileToIntArray(String fileName){
        int[] array = null;
        int i = 0;
        try{
            int totalLineas = countFileLines(fileName);
            array = new int[totalLineas];

            File file = new File("C:\\archivos\\" + fileName);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String linea;
            while( (linea = br.readLine()) != null ){
                array[i] = Integer.parseInt(linea.trim());
                i++;
            }
            fr.close();
        } catch(Exception e){
            System.out.println("Error al leer archivo: " + e);
        }
        return array;
    }

    // contar líneas del archivo
    public int countFileLines(String fileName){
        int contador = 0;
        try{
            File file = new File("C:\\archivos\\" + fileName);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            while( br.readLine() != null ){
                contador++;
            }
            fr.close();
        } catch(Exception e){
            System.out.println("Error al contar líneas: " + e);
        }
        return contador;
    }

    // guardar arreglo en archivo
    public void writeIntArrayToFile(String fileName, int[] array){
        try{
            FileWriter fw = new FileWriter("C:\\archivos\\" + fileName);
            PrintWriter pw = new PrintWriter(fw);
            for (int n : array) {
                pw.println(n);
            }
            pw.close();
        } catch(Exception e){
            System.out.println("Error al crear archivo: " + e);
        }
    }

    // hash
    public void insertar(int valor){
        int indice = valor % TAM;
        tabla[indice].add(valor);
    }

    public void llenarHash(int[] datos){
        for (int v : datos) {
            insertar(v);
        }
    }

    // pasar hash,arreglo ordenable
    public int[] obtenerDatosOrdenados(){
        int total = 0;
        for (LinkedList<Integer> l : tabla)
            total += l.size();

        int[] arreglo = new int[total];
        int k = 0;
        for (LinkedList<Integer> l : tabla)
            for (int v : l)
                arreglo[k++] = v;

        // ordenamiento simple burbuja para no meter otros algoritmos
        for (int i = 0; i < arreglo.length - 1; i++)
            for (int j = 0; j < arreglo.length - 1; j++)
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }

        return arreglo;
    }

    //procesocompleto
    public void ejecutarHashSort(){
        try{
            System.out.print("Nombre del archivo a ordenar: ");
            String archivoEntrada = reader.readLine();

            int[] datos = fileToIntArray(archivoEntrada);

            llenarHash(datos);

            int[] ordenados = obtenerDatosOrdenados();

            System.out.print("Nombre del archivo resultado: ");
            String archivoSalida = reader.readLine();

            writeIntArrayToFile(archivoSalida, ordenados);

            System.out.println("Ordenamiento por Hash completado.");
            System.out.println("Resultado guardado en: " + archivoSalida);

        } catch(Exception e){
            System.out.println("Error: " + e);
        }
    }
    public static void main(String[] args) {
        hashsort h = new hashsort();
        h.ejecutarHashSort();
    }
}
