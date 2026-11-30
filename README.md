# Calculadora de Matrices con Imágenes RGB

Proyecto final de Lógica de Programación - Tercer Parcial
Universidad La Salle Bajío - Grupo ISSC 102

## Descripción

Es un programa en Java que funciona en consola. Carga dos imágenes, saca los valores RGB de cada píxel y los guarda en una matriz de 300 x 300 x 3. Con esas matrices se pueden hacer operaciones (sumar, restar, mezclar, cambiar el brillo e invertir colores), y el resultado se guarda como una imagen nueva en PNG.

Lo hicimos así porque capturar matrices grandes a mano es muy tardado, y con una imagen los datos se obtienen solos.

## Integrantes

- Emiliano Hernández Aguilar
- Bárbara Meza Lozano
- José Mariano Lozano Aldana
- Víctor Manuel Escobedo Guerra

## Requisitos

- Tener instalado Java (JDK 11 o más nuevo). Nosotros lo probamos con Java 26.
- VS Code con la extensión "Extension Pack for Java", o usar la terminal.
- No se necesita instalar nada más. Solo usamos clases que ya trae Java (Scanner, File, BufferedImage, ImageIO, Color e IOException).

## Archivos

- `CalculadoraRGB.java`: el código del programa.
- `imagenes/`: carpeta con imágenes de prueba. Aquí también se guardan las imágenes que crea el programa.
  - `loro.jpg` y `mariposa.jpg`: imágenes que sí funcionan.
  - `prueba_500x200.jpg` y `prueba_menor.jpg`: imágenes que miden menos de 300 píxeles, para probar que el programa las rechaza.

## Cómo ejecutarlo

Importante: hay que ejecutarlo desde la carpeta del proyecto (donde están `CalculadoraRGB.java` y la carpeta `imagenes`). Si no, el programa no encuentra las imágenes.

**En VS Code:**
1. Descargar el repositorio (botón verde "Code" y luego "Download ZIP") y descomprimirlo.
2. En VS Code ir a File > Open Folder y abrir la carpeta del proyecto.
3. Abrir `CalculadoraRGB.java` y darle a Run.

**En la terminal:**
```
java CalculadoraRGB.java
```

## Cómo usarlo

1. Escribir `si` cuando pregunte si estás listo.
2. Elegir la opción 1 y escribir la ruta de las dos imágenes, por ejemplo `imagenes/loro.jpg` y `imagenes/mariposa.jpg`.
3. Elegir una operación del menú:
   - 2: ver los valores RGB de los primeros 5x5 píxeles
   - 3: sumar las imágenes
   - 4: restar las imágenes
   - 5: mezclar (promedio de las dos)
   - 6: ajustar brillo (con un porcentaje, 100 = igual)
   - 7: invertir colores
4. Escribir un nombre para guardar el resultado. Se guarda en la carpeta `imagenes` como PNG.
5. Opción 8 para salir.
