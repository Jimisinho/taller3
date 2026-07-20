import java.util.Scanner;

public class comprobacion {
    public static void main(String[] args) {
       Scanner Analizador = new Scanner(System.in);
       System.out.println("Bienvenido al programa de registro de datos personales.");
        System.out.print("Ingrese su Edad: ");
        int edad = Analizador.nextInt();
        System.out.print("Ingrese su Altura: ");
        double altura = Analizador.nextDouble();
        System.out.print("Ingrese su Peso: ");
        double peso = Analizador.nextDouble();
        System.out.print("Ingrese su sexo (Masculino M /Femenino F): ");
        char sexo = Analizador.next().charAt(0);
        double limitedecalorias = 0;
        if (sexo == 'M' || sexo == 'm') {
            limitedecalorias = 88.362 + (13.397 * peso) + (4.799 * altura) - (5.677 * edad);
        } else if (sexo == 'F' || sexo == 'f') {
            limitedecalorias = 447.593 + (9.247 * peso) + (3.098 * altura) - (4.330 * edad);
            System.out.println("Esta usted embarazada? (S/N): ");
            char embarazada = Analizador.next().charAt(0);
            if (embarazada == 'S' || embarazada == 's') {
                limitedecalorias += 300; // Ajuste para mujeres embarazadas
            } else if (embarazada == 'N' || embarazada == 'n') {
                // No se realiza ningún ajuste si no está embarazada
            } else {

                System.out.println("Respuesta no válida. Por favor ingrese S o N.");
                return;
            }
            } else {
            
        
            System.out.println("Sexo no válido. Por favor ingrese M o F.");
            return;


        }
        System.out.println("MENÚ DE COMIDAS");
        System.out.println("1. Desayuno");
        System.out.println("2. Almuerzo");
        System.out.println("3. Merienda");
        System.out.println("4. Snacks");
        System.out.print("Seleccione una opción : ");
        int opcionComida = Analizador.nextInt();
        double porcentajesdecomida = 0;
        switch (opcionComida) {
            case 1:
                porcentajesdecomida = 0.25; 
                break;
            case 2:
                porcentajesdecomida = 0.50;
                break;
            case 3:
                porcentajesdecomida = 0.25;
                break;
            case 4:
                porcentajesdecomida = 0.30;
                break;
            default:
                System.out.println("Opción no válida.");
                return;
        }
        double caloriaspermitidas = limitedecalorias * porcentajesdecomida;
        System.out.println("Su límite de calorías para esta comida es: " + caloriaspermitidas + "  calorias");
   
    double totaldeproteinas = 0;
    double totaldecarbohidratos = 0;
    double totaldegrasas = 0;
    double totaldecalorias = 0;
    char continuar;
    
    do {
    System.out.println("");
    System.out.println("VALOR NUTRICIONAL");
   
    System.out.println(" 1. Proteinas ");
    System.out.println(" 2. Carbohidratos ");
    System.out.println(" 3. Grasas ");
    System.out.println(" 4. Calorias ");
    System.out.print( "Ingrese la opcion que quiere seleccionar (1-4): ");
    int opcion = Analizador.nextInt();
     System.out.print("Ingrese la cantidad en gramos: ");
    double cantidad = Analizador.nextDouble();
     switch (opcion) {
        case 1:
            totaldeproteinas += cantidad;

            break;
        case 2:
             totaldecarbohidratos += cantidad;
            break;
        case 3:
              totaldegrasas += cantidad;
            break;
        case 4:
            totaldecalorias += cantidad;

            if (totaldecalorias > caloriaspermitidas) {
                System.out.println("Ha excedido su límite de calorías diarias.");
            } else {
                System.out.println("Aún puede consumir más calorías hoy.");
            }
            break;
        default:
            System.out.println("Opción no válida.");
            break;

    
    }
    System.out.print("¿Desea ingresar otro nutriente? (S/N): ");
    continuar = Analizador.next().charAt(0);
   } while (continuar =='S' || continuar == 's');
   double limiteminimodecalorias = caloriaspermitidas -100;
   double limitemaximodecalorias = caloriaspermitidas +100;
   double minimodeproteinas = 15;
   double maximodegrasas = 30;
   boolean caloriasCorrectas = (totaldecalorias >= limiteminimodecalorias && totaldecalorias <= limitemaximodecalorias);
   boolean proteinasCorrectas = (totaldeproteinas >= minimodeproteinas);
   boolean grasasCorrectas = (totaldegrasas <= maximodegrasas);
   if (caloriasCorrectas && proteinasCorrectas && grasasCorrectas) {
        System.out.println("¡Felicidades! Ha cumplido con los requisitos nutricionales.");
    } else {
        
        System.out.println("No ha cumplido con los requisitos nutricionales.");
       if (!caloriasCorrectas) {
                if (totaldecalorias < limiteminimodecalorias) {
                    System.out.printf("  - Calorías insuficientes: Consumió %.2f kcal de un rango ideal de %.2f - %.2f kcal.\n", 
                            totaldecalorias, limiteminimodecalorias, limitemaximodecalorias);
                } else {
                    System.out.printf("  - Exceso de calorías: Consumió %.2f kcal de un rango ideal de %.2f - %.2f kcal.\n", 
                            totaldecalorias, limiteminimodecalorias, limitemaximodecalorias);
                }
            }
            if (!proteinasCorrectas) {
                System.out.printf("  - Proteínas deficientes: Consumió %.2f g. Se recomienda al menos %.2f g para este plato.\n", 
                        totaldeproteinas, minimodeproteinas);
            }
            if (!grasasCorrectas) {
                System.out.printf("  - Exceso de grasas: Consumió %.2f g. Se recomienda no superar los %.2f g en esta comida.\n", 
                        totaldegrasas, maximodegrasas);
            }
    }
    System.out.println("===============================================================");
    

}

}
