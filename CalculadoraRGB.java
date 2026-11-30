import java.util.Scanner; //lee lo que el usuario escribe con el teclado
import java.io.File; //representa un archivo a partir de su ruta
import java.awt.image.BufferedImage; //guarda una imagen en memoria para trabajar con sus pixeles
import javax.imageio.ImageIO; //lee y guarda archivos de imagen (PNG, JPG)
import java.io.IOException; //error que puede pasar al leer o guardar un archivo
import java.awt.Color; //separa un color en rojo, verde y azul,  y los vuelve a juntar

public class CalculadoraRGB {

    // Medida de las imágenes con las que trabaja el programa (300 x 300 píxeles)
    static final int TAMANO = 300;

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Antes de empezar mostramos las instrucciones hasta que el usuario diga que
        // está listo
        boolean listo = false;
        while (!listo) {

            System.out.println("Antes de empezar, lee estas instrucciones:\n");
            System.out.println("- Usa imágenes PNG o JPG de al menos 300 x 300 píxeles");
            System.out.println("- Si tu imagen es más grande, el programa toma un cuadro de 300 x 300 del centro");
            System.out.println("- Crea una carpeta llamada 'imagenes' en la misma carpeta donde está este programa");
            System.out.println("  Ahí se van a guardar las imágenes que crees");
            System.out.println("- Evita rutas con comillas o con símbolos como º o ñ");
            System.out.println("- Para cargar una imagen escribe su ruta, por ejemplo: imagenes/perro.jpg\n");

            System.out.print("¿Estás listo para iniciar? (si/no): ");
            // trim quita los espacios
            String respuesta = entrada.nextLine().trim();

            // equalsIgnoreCase compara sin importar mayúsculas o minúsculas (si, Si, SI
            // cuentan igual)
            if (respuesta.equalsIgnoreCase("si") || respuesta.equalsIgnoreCase("sí")) {
                listo = true;
                System.out.println("Inicia");
            } else if (respuesta.equalsIgnoreCase("no")) {
                System.out.println("Escribe 'si' cuando estes listo");
            } else {
                System.out.println("Solo escribe si o no\n");
            }
        }

        int opcion = 0;

        BufferedImage imagen1 = null;
        BufferedImage imagen2 = null;

        // Aquí se guardan los colores de cada imagen
        int[][][] matriz1 = null;
        int[][][] matriz2 = null;

        // Aquí se guarda el resultado de sumar, restar, mezclar
        int[][][] resultado = null;

        do {
            mostrarMenu();
            while (!entrada.hasNextInt()) {
                System.out.println("Ingresa un número valido 1 - 8:");
                entrada.next();
            }
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                case 1:

                    // Borramos lo que hubiera de una carga anterior
                    matriz1 = null;
                    matriz2 = null;

                    imagen1 = cargarImagen(entrada);

                    // Si la primera imagen no cumple, ya no pedimos la segunda
                    if (imagen1 == null) {
                        System.out.println(
                                "No se pudo cargar la primera imagen, intenta de nuevo con la opción 1 del menú");
                        break;
                    }

                    imagen2 = cargarImagen(entrada);

                    // Si la segunda imagen no cumple, avisamos y regresamos al menú
                    if (imagen2 == null) {
                        System.out.println(
                                "No se pudo cargar la segunda imagen, intenta de nuevo con la opción 1 del menú");
                        break;
                    }

                    // Si llegamos hasta aquí, las dos imágenes son validas
                    System.out.println("Las dos imágenes se cargaron correctamente");

                    // Convertimos cada imagen en su matriz de colores
                    matriz1 = imagenAMatriz(imagen1);
                    matriz2 = imagenAMatriz(imagen2);

                    break;
                case 2:
                    System.out.println("Ver valores RGB");

                    // Si todavía no hay imágenes cargadas, no hay nada que mostrar, por eso pedimos
                    // que primero cargue una imagen
                    if (matriz1 == null) {
                        System.out.println("Primero carga las imágenes con la opción 1.");
                        break;
                    }

                    // Preguntamos qué imagen quiere revisar
                    System.out.println("¿Qué imagen quieres revisar? (1 o 2):");
                    int numImagen = leerNumero(entrada);

                    // Mostramos la matriz de la imagen que eligió
                    if (numImagen == 1) {
                        verValores(matriz1);
                    } else if (numImagen == 2) {
                        verValores(matriz2);
                    } else {
                        System.out.println("Solo puedes elegir 1 o 2.");
                    }

                    break;
                case 3:
                    System.out.println("Sumar imágenes");

                    if (matriz1 == null) {
                        System.out.println("Primero carga las imágenes con la opción 1.");
                        break;
                    }

                    // Sumamos las dos matrices y guardamos el resultado como imagen
                    resultado = sumar(matriz1, matriz2);
                    guardarImagen(resultado, entrada);
                    break;
                case 4:
                    System.out.println("Restar imágenes");

                    if (matriz1 == null) {
                        System.out.println("Primero carga las imágenes con la opción 1.");
                        break;
                    }

                    // Restamos la imagen 2 a la imagen 1 y guardamos el resultado
                    resultado = restar(matriz1, matriz2);
                    guardarImagen(resultado, entrada);
                    break;
                case 5:
                    System.out.println("Mezclar imágenes");

                    if (matriz1 == null) {
                        System.out.println("Primero carga las imágenes con la opción 1.");
                        break;
                    }

                    // Sacamos el promedio de las dos imágenes y guardamos el resultado
                    resultado = mezclar(matriz1, matriz2);
                    guardarImagen(resultado, entrada);
                    break;
                case 6:
                    System.out.println("Ajustar brillo");

                    if (matriz1 == null) {
                        System.out.println("Primero carga las imágenes con la opción 1.");
                        break;
                    }

                    opcionBrillo(matriz1, matriz2, entrada);
                    break;
                case 7:
                    System.out.println("Invertir colores");

                    // Sin imágenes no hay colores que invertir
                    if (matriz1 == null) {
                        System.out.println("Primero carga las imágenes con la opción 1.");
                        break;
                    }

                    opcionInvertir(matriz1, matriz2, entrada);
                    break;
                case 8:
                    System.out.println("Salir");
                    break;
                default:
                    System.out.println("Opción invalida");
                    break;
            }

        } while (opcion != 8);

        entrada.close();

    }

    // MENÚ
    public static void mostrarMenu() {

        System.out.println();
        System.out.println("--------------------------");
        System.out.println("CALCULADORA DE MATRICES");
        System.out.println("MENÚ");
        System.out.println("1. Cargar imágenes");
        System.out.println("2. Ver valores RGB");
        System.out.println("3. Sumar imágenes");
        System.out.println("4. Restar imágenes");
        System.out.println("5. Mezclar imágenes");
        System.out.println("6. Ajustar brillo");
        System.out.println("7. Invertir colores");
        System.out.println("8. Salir");
        System.out.println("Escribe el número de la opción que desea para continuar:");
    }

    // OPCIÓN 1: CARGAR IMÁGENES
    public static BufferedImage cargarImagen(Scanner entrada) {
        System.out.println("Ingresa la ruta de la imagen (PNG O JPG): ");
        String ruta = entrada.nextLine();

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            System.out.println("La imagen no existe");
            return null;
        }

        try {
            BufferedImage imagen = ImageIO.read(archivo);

            if (imagen == null) {
                System.out.println("La imagen no es válida");
                return null;
            }

            // Revisamos que la imagen mida al menos 300 x 300
            if (imagen.getWidth() < TAMANO || imagen.getHeight() < TAMANO) {
                System.out.println("La imagen debe medir al menos 300 x 300 píxeles.");
                return null;
            }

            // Calculamos dónde empieza el recorte para que quede centrado
            int x = (imagen.getWidth() - TAMANO) / 2;
            int y = (imagen.getHeight() - TAMANO) / 2;

            // Recortamos un cuadro de 300 x 300 y lo entregamos al main
            return imagen.getSubimage(x, y, TAMANO, TAMANO);

        } catch (IOException e) {
            System.out.println("Error al cargar las imagenes");
            return null;
        }

    }

    // Convierte una imagen en una matriz de [fila][columna][canal]
    public static int[][][] imagenAMatriz(BufferedImage imagen) {

        // 300 filas, 300 columnas y 3 canales (0 = rojo, 1 = verde, 2 = azul)
        int[][][] matriz = new int[TAMANO][TAMANO][3];

        // fila va de arriba hacia abajo
        for (int fila = 0; fila < TAMANO; fila++) {
            // columna va de izquierda a derecha
            for (int columna = 0; columna < TAMANO; columna++) {

                // getRGB pide primero la columna (x) y después la fila (y)
                Color color = new Color(imagen.getRGB(columna, fila));

                // Guardamos cada parte del color en su canal
                matriz[fila][columna][0] = color.getRed();
                matriz[fila][columna][1] = color.getGreen();
                matriz[fila][columna][2] = color.getBlue();

            }

        }
        return matriz;
    }

    // OPCIÓN 2: VER VALORES RGB
    public static void verValores(int[][][] matriz) {

        System.out.println("Valores RGB, de los primeros 5x5 pixeles");
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                // print (sin ln) escribe en la misma línea
                System.out.print("[" + matriz[fila][columna][0] + ", "
                        + matriz[fila][columna][1] + ", "
                        + matriz[fila][columna][2] + "] ");
            }
            // Al terminar cada fila, bajamos a la siguiente línea
            System.out.println();
        }
    }

    // OPCIÓN 3: SUMAR IMÁGENES
    // Suma las dos matrices píxel por píxel. C = A + B
    public static int[][][] sumar(int[][][] matrizA, int[][][] matrizB) {
        int[][][] matrizC = new int[TAMANO][TAMANO][3];

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                // El tercer for recorre los 3 canales: rojo, verde y azul
                for (int canal = 0; canal < 3; canal++) {
                    int suma = matrizA[fila][columna][canal] + matrizB[fila][columna][canal];
                    matrizC[fila][columna][canal] = limitar(suma);
                }
            }
        }
        return matrizC;
    }

    // OPCIÓN 4: RESTAR IMÁGENES
    // Resta la segunda matriz a la primera píxel por píxel. C = A - B
    public static int[][][] restar(int[][][] matrizA, int[][][] matrizB) {
        int[][][] matrizC = new int[TAMANO][TAMANO][3];

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                for (int canal = 0; canal < 3; canal++) {
                    int resta = matrizA[fila][columna][canal] - matrizB[fila][columna][canal];
                    matrizC[fila][columna][canal] = limitar(resta);
                }
            }
        }
        return matrizC;
    }

    // OPCIÓN 5: MEZCLAR IMÁGENES
    // Mezcla las dos imágenes sacando el promedio: C = (A + B) / 2
    public static int[][][] mezclar(int[][][] matrizA, int[][][] matrizB) {
        int[][][] matrizC = new int[TAMANO][TAMANO][3];

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                for (int canal = 0; canal < 3; canal++) {
                    // El promedio de dos números entre 0 y 255 nunca se sale del rango
                    matrizC[fila][columna][canal] = (matrizA[fila][columna][canal] + matrizB[fila][columna][canal]) / 2;
                }
            }
        }
        return matrizC;
    }

    // OPCIÓN 6: AJUSTAR BRILLO
    // Pregunta a que imagen y cuánto brillo, y guarda el resultado
    public static void opcionBrillo(int[][][] matriz1, int[][][] matriz2, Scanner entrada) {
        System.out.println("¿A qué imagen le quieres cambiar el brillo? (1 o 2):");
        int imagenBrillo = leerNumero(entrada);

        if (imagenBrillo != 1 && imagenBrillo != 2) {
            System.out.println("Solo puedes elegir 1 o 2.");
            return;
        }

        // El brillo se pide en porcentaje para no usar decimales
        System.out.println(
                "Escribe el porcentaje de brillo (100 = igual, más de 100 = más claro, menos de 100 = más oscuro):");
        int porcentaje = leerNumero(entrada);

        // Un brillo negativo no tiene sentido
        if (porcentaje < 0) {
            System.out.println("El porcentaje no puede ser negativo.");
            return;
        }

        // Convertimos el porcentaje en el escalar k (por ejemplo, 150% = 1.5)
        double k = porcentaje / 100.0;

        int[][][] resultado;
        if (imagenBrillo == 1) {
            resultado = ajustarBrillo(matriz1, k);
        } else {
            resultado = ajustarBrillo(matriz2, k);
        }
        guardarImagen(resultado, entrada);
    }

    // Multiplica cada color por un número k (producto por escalar): C = k * A
    public static int[][][] ajustarBrillo(int[][][] matriz, double k) {
        int[][][] matrizC = new int[TAMANO][TAMANO][3];

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                for (int canal = 0; canal < 3; canal++) {
                    // (int) quita los decimales del resultado
                    int nuevoValor = (int) (matriz[fila][columna][canal] * k);
                    matrizC[fila][columna][canal] = limitar(nuevoValor);
                }
            }
        }
        return matrizC;
    }

    // OPCIÓN 7: INVERTIR COLORES
    // Pregunta que imagen se va a invertir y guarda el resultado
    public static void opcionInvertir(int[][][] matriz1, int[][][] matriz2, Scanner entrada) {
        System.out.println("¿Qué imagen quieres invertir? (1 o 2):");
        int imagenInvertir = leerNumero(entrada);

        int[][][] resultado;
        if (imagenInvertir == 1) {
            resultado = invertir(matriz1);
        } else if (imagenInvertir == 2) {
            resultado = invertir(matriz2);
        } else {
            System.out.println("Solo puedes elegir 1 o 2.");
            return;
        }
        guardarImagen(resultado, entrada);
    }

    // A cada pixel le restamos su color al blanco. C = (255, 255, 255) - A
    public static int[][][] invertir(int[][][] matriz) {
        int[][][] matrizC = new int[TAMANO][TAMANO][3];

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                for (int canal = 0; canal < 3; canal++) {
                    // Aquí tampoco usamos limitar porque 255 menos un número de 0 a 255 siempre
                    // queda entre 0 y 255
                    matrizC[fila][columna][canal] = 255 - matriz[fila][columna][canal];
                }
            }
        }
        return matrizC;
    }

    // HERRAMIENTAS QUE USAN VARIAS OPCIONES

    // Lee un número entero; si el usuario escribe letras, vuelve a preguntar
    public static int leerNumero(Scanner entrada) {
        while (!entrada.hasNextInt()) {
            System.out.println("Escribe un número:");
            entrada.next();
        }
        int numero = entrada.nextInt();
        entrada.nextLine();
        return numero;
    }

    // Deja un valor de color dentro del rango 0 a 255
    public static int limitar(int valor) {
        if (valor > 255) {
            return 255;
        }
        if (valor < 0) {
            return 0;
        }
        return valor;
    }

    // Convierte una matriz de colores otra vez en imagen
    public static BufferedImage matrizAImagen(int[][][] matriz) {
        // Creamos una imagen vacía de 300 x 300 sin transparencia
        BufferedImage imagen = new BufferedImage(TAMANO, TAMANO, BufferedImage.TYPE_INT_RGB);

        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                // Juntamos rojo, verde y azul en un solo color
                Color color = new Color(matriz[fila][columna][0],
                        matriz[fila][columna][1],
                        matriz[fila][columna][2]);

                // setRGB también pide primero la columna (x) y después la fila (y)
                imagen.setRGB(columna, fila, color.getRGB());
            }
        }
        return imagen;
    }

    // Pide un nombre y guarda el resultado como PNG en la carpeta imagenes
    public static void guardarImagen(int[][][] matriz, Scanner entrada) {
        System.out.println("Escribe el nombre para guardar la imagen (por ejemplo: resultado):");
        String nombre = entrada.nextLine().trim();

        // El nombre no puede estar vacío
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío. No se guardó la imagen.");
            return;
        }

        // Si el usuario no escribió .png, se lo agregamos
        if (!nombre.endsWith(".png")) {
            nombre = nombre + ".png";
        }

        BufferedImage imagen = matrizAImagen(matriz);
        File archivo = new File("imagenes/" + nombre);

        try {
            ImageIO.write(imagen, "png", archivo);
            System.out.println("Imagen guardada en: imagenes/" + nombre);
        } catch (IOException e) {
            System.out.println("Error al guardar la imagen");
        }
    }
}