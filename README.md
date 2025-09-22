SimuladorPilasUndoRedo

Este proyecto en Java simula un editor de texto con funcionalidades de deshacer y rehacer, usando estructuras tipo pila. 
Es ideal para comprender el uso de estructuras en la gestión de acciones reversibles.

Objetivos:
- Aplicar el concepto de pila y nodo en un entorno práctico.
- Implementar un menú participativo en la consola.
- Simular operaciones de edición con control de cambios.
- Documentar el proyecto con evidencia visual y buena estructura.


Estructura del proyecto

SimuladorPilasUndoRedo/
- src/
  - editor/  
    -EditorTexto.java 
  -estructuras/
    -Nodo.java
    -Pila.java
  -Capturas/ 
    -ejecucion1.png
    -ejecucion2.1.png
    -ejecucion2.2.png
    -ejecucion2.3.png 
    -ejecucion2.4.png 
  -README.md

Código

Ejecución del programa

 Menú inicial

![Menú inicial](Capturas/ejecucion1.png)

---

Ejemplo de uso

1. **Escribir texto**

   ![Escribir texto](Capturas/ejecucion2.1.png)

2. **Deshacer**

   ![Deshacer](Capturas/ejecucion2.2.png)

3. **Rehacer**

   ![Rehacer](Capturas/ejecucion2.3.png)

4. **Mostrar texto actual**

   ![Mostrar texto](Capturas/ejecucion2.4.png)


 Compilación y ejecución

Desde la terminal, dentro del proyecto:

bash
javac src/editor/EditorTexto.java src/estructuras/Pila.java src/estructuras/Nodo.java
java -cp src editor.EditorTexto

Clases principales
Nodo.java: encapsula un dato tipo String.

Pila.java: implementación de pila con métodos push, pop, peek, isEmpty.

EditorTexto.java: contiene el menú interactivo y la lógica de edición.

Este proyecto fue hecho por Manuela Alejandra Toro Arias como entrega individual para la actividad de  estructuras de datos en Java, documentación clara y evidencia visual.
