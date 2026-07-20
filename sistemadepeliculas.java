import java.util.Scanner;

public class sistemadepeliculas{
    public static vo4id main(String[] args) {
        Scanner orden = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("            Bienvennido al sistema de ordenar peliculas");
        System.out.println("===============================================================");
        System.out.println("¿Cuantas peliculas desea registrar?: ");
        int cantidad = orden.nextInt();
        orden.nextLine(); // Limpiar el buffer
        String[] peliculas = new String[cantidad];
        String[] generos = new String[cantidad];
        int[] lanzamiento = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.println("Ingrese el nombre de la pelicula " + (i + 1) + ": ");
            peliculas[i] = orden.nextLine();
            System.out.println("Ingrese el genero de la pelicula " + (i + 1) + ": ");
            generos[i] = orden.nextLine();
            System.out.println("Ingrese el año de lanzamiento de la pelicula " + (i + 1) + ": ");
            lanzamiento[i] = orden.nextInt();
            orden.nextLine(); // Limpiar el buffer
        }
        for (int i = 0; i < cantidad; i++) {
        for (int j = i + 1; j < cantidad; j++) {
                if (lanzamiento[i] > lanzamiento[j]) {
                 
                    String tempPelicula = peliculas[i];
                    peliculas[i] = peliculas[j];
                    peliculas[j] = tempPelicula;
                   
                    String tempGenero = generos[i];
                    generos[i] = generos[j];
                    generos[j] = tempGenero;
                  
                    int tempLanzamiento = lanzamiento[i];
                    lanzamiento[i] = lanzamiento[j];
                    lanzamiento[j] = tempLanzamiento;
                }
            }

        }
        System.out.println("===============================================================");
        System.out.println("            Peliculas ordenadas por año de lanzamiento");
        System.out.println("===============================================================");
        System.out.printf("%-6s | %-25s | %-15s\n", "AÑO", "TÍTULO", "GÉNERO");
        System.out.println("----------------------------------------------------------------------");
        for (int i = 0; i < cantidad; i++) {
            System.out.printf("%-6d | %-25s | %-15s\n", lanzamiento[i], peliculas[i], generos[i]);
        }
        System.out.println("===============================================================");
    }    
}