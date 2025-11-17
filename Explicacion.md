# EXPLICACION DE LOS EJERCICIOS DE REFUERZO

### EJERCICIO 1:

En este ejercicio el usuario le pide al programa que muestre todos los números primos que están dentro de un rango que él mismo ingresa.
Primero el programa solicita dos valores: el número donde empieza el rango y el número donde termina.

Luego el programa revisa cada número entre ese inicio y ese fin. Para saber si un número es primo, se usa la función Primo(), que lo que hace es:

- Revisar si el número es menor o igual a 1 (si es así, no es primo).

- Probar divisores desde el 2 hasta la raíz cuadrada del número.

- Si algún divisor lo divide exacto, entonces no es primo.

- Si no encuentra divisores, el número sí es primo.

Ya después, en el main, se recorre todo el rango y cada vez que un número resulte ser primo, se imprime en pantalla.

### EJERCICIO 2:

En este ejercicio el usuario le pide al programa que genere una cantidad de números de la serie de Fibonacci, según el valor que él mismo ingrese.
El programa primero solicita un número, que representa cuántas posiciones de la serie se van a mostrar.

- Después se inicializan tres variables que permiten construir la serie:

- numeroAnterior1 empieza en 0

- numeroAnterior2 empieza en 1

- fibonacci empieza en 0

Estas variables sirven para ir sumando los dos números anteriores y así formar el siguiente número de Fibonacci.

Luego se usa un ciclo for que se repite desde 0 hasta el número que ingresó el usuario.
En cada repetición se imprime el valor actual de fibonacci y después se actualizan los valores sumando los dos números anteriores para generar el siguiente.


### EJERCICIO 3:

En este ejercicio el programa le pide al usuario cuántos estudiantes va a evaluar.
Cuando el usuario ingresa ese número, el programa crea un arreglo donde se van a guardar todas las notas.

Luego se usa un ciclo for para pedir cada nota una por una.
Cada vez que el usuario escribe una nota, el programa la guarda en el arreglo y también la va sumando para poder calcular el promedio después.

Cuando ya se han ingresado todas las notas, el programa calcula el promedio dividiendo la suma total entre la cantidad de estudiantes.

Después se usa otro ciclo para contar cuántos estudiantes tienen una nota mayor que el promedio.
Cada vez que una nota supera ese valor, se aumenta un contador.

- Al final, el programa muestra dos resultados:

- El promedio general de todas las notas.

La cantidad de estudiantes que quedaron por encima del promedio.


### EJERCICIO 4:

El programa le pide al usuario un número.
Luego muestra la tabla de multiplicar de ese número desde el 1 hasta el 10.
Para eso usa un ciclo for que multiplica el número por cada valor entre 1 y 10.
Cada resultado se imprime de forma ordenada para que se vea como una tabla.

### EJERCICIO 5:

El programa genera un número aleatorio entre 1 y 50.
Luego el usuario intenta adivinarlo.
Cada vez que ingresa un número, el programa le dice si debe intentar con uno “más alto” o “más bajo”.
Cuando acierta, el programa termina y le indica que lo logró.
Este ejercicio usa un bucle que solo se detiene cuando el usuario adivina el número.

### EJERCICIO 6

El programa le pide al usuario su día, mes y año de nacimiento.
Luego toma la fecha actual y hace los cálculos para saber cuántos años, meses y días exactos tiene la persona.
Se usan condiciones porque a veces todavía no ha pasado el mes o el día del cumpleaños.
Finalmente, muestra la edad exacta calculada.

### EJERCICIO 7

El programa muestra un menú con cuatro opciones y, dependiendo de lo que la persona elija, se ejecuta la acción. Si el usuario elige consultar el saldo, simplemente se muestra el valor actual. Si quiere depositar, el programa le pide cuánto va a ingresar y se lo suma al saldo. Si decide retirar, el programa primero revisa si tiene suficiente dinero; si no, le avisa que no hay fondos, y si sí tiene, se lo descuenta del saldo.

### EJERCICIO 8

El usuario debe ingresar varios números.
El programa va comparando cada número con los valores máximo y mínimo guardados hasta ese momento.
Al final del ciclo, ya sabe cuál fue el número más grande y cuál fue el más pequeño.
Los dos valores se muestran al final

### EJERCICIO 9

El usuario escribe una oración completa.
El programa separa las palabras usando los espacios.
Luego cuenta cuántas palabras hay en total.
También suma la cantidad de letras de todas las palabras para calcular la longitud promedio.
Se muestra cuántas palabras tiene la oración y cuál fue la longitud promedio.

### EJERCICIO 10

El usuario ingresa una contraseña.
El programa revisa si cumple con los requisitos de seguridad:

- Mínimo 8 caracteres

- Una mayúscula

- Una minúscula

- Un número

Se revisa carácter por carácter usando un ciclo.
Si cumple todo, la contraseña es válida; si no, se indica qué requisitos faltan.


# PROGRAMACION ORIENTADA A OBJETO

### EJERCICIO 11
En este ejercicio hice una clase llamada Persona, donde coloqué tres atributos básicos: nombre, edad y documento.
La idea era aplicar encapsulamiento, así que dejé los atributos privados y usé getters y setters.
También hice un método que me permite saber si una persona es mayor de edad. Ese método simplemente revisa si la edad es mayor o igual a 18 y devuelve true o false.
Este ejercicio me ayudó a practicar cómo organizar una clase y cómo crear métodos que devuelven información
### EJERCICIO 12

Aquí creé una clase Vehículo con los datos más importantes: marca, modelo y velocidad.
La velocidad empieza en cero y luego hice dos métodos:

- acelerar() → aumenta la velocidad.

- frenar() → disminuye la velocidad sin dejar que quede negativa.
Este ejercicio me sirvió para practicar encapsulamiento y también cómo modificar atributos desde métodos dentro de la misma clase.

### EJERCICIO 13

En este ejercicio hice una clase CuentaBancaria con el saldo, el titular y el número de cuenta.
Le agregué tres métodos:

- depositar() → suma dinero al saldo.

- retirar() → resta dinero, pero sin permitir que el saldo quede en negativo.

- mostrarSaldo() → muestra cuánto dinero tiene la cuenta.
Lo importante de este ejercicio fue aprender a validar datos y manejar correctamente los métodos que modifican el estado del objeto.

### EJERCICIO 14

Aquí hice una clase Estudiante con nombre, programa y una lista de calificaciones.
Le agregué dos métodos importantes:

- calcularPromedio() → suma todas las notas y calcula el promedio.

- aprobo() → revisa si el promedio es suficiente para decir que aprobó.
Este ejercicio me ayudó a trabajar con listas dentro de una clase y con métodos que hacen cálculos.

### EJERCICIO 15
En este ejercicio trabajé herencia.
Primero hice una clase base llamada Animal con un método llamado hacerSonido().
Luego creé dos clases hijas: Perro y Gato, y cada una sobrescribió el método para devolver su propio sonido.
Esto sirve para entender polimorfismo, porque aunque use un objeto de tipo Animal, cada uno hace su sonido diferente.
### EJERCICIO 16

Aquí creé una clase Producto, que tiene nombre, precio y cantidad.
Después hice otra clase llamada Inventario, que tiene una colección (lista) de productos.
Esta clase puede:

- agregar productos

- buscar productos

calcular el valor total del inventario
Este ejercicio me sirvió para practicar composición, porque la clase Inventario contiene objetos de tipo Producto.

### EJERCICIO 17

En este ejercicio creé tres clases: Curso, Docente y Estudiante.
Cada curso tiene un docente asignado y varios estudiantes en una lista.
El método principal del Curso es mostrarEstudiantes(), que imprime todos los estudiantes del curso.
Es un ejercicio para aprender relaciones uno a muchos y cómo un objeto puede contener otros objetos relacionados entre sí.

### EJERCICIO 18

Aquí comencé con una clase base llamada Figura, que tiene un método calcularArea().
Luego creé tres clases hijas: Cuadrado, Círculo y Triángulo, y cada una hizo su propio cálculo del área.
La idea es que, aunque todas son figuras, cada una responde de manera diferente cuando se llama al mismo método. Esto es polimorfismo puro.

### EJERCICIO 19

En este ejercicio hice una clase Personaje con nombre, vida y poder.
La parte más importante es el método atacar(), que le quita puntos de vida a otro personaje según su poder.
Luego simulé una pequeña batalla entre dos personajes atacándose entre sí.
Este ejercicio sirve para practicar cómo dos objetos pueden interactuar entre ellos.

### EJERCICIO 20

Aquí hice una clase Reloj que tiene hora, minuto y segundo.
El método principal es incrementarSegundo(), que suma un segundo y ajusta los minutos y horas cuando se pasa de 59.
También hice un método para mostrar la hora de forma ordenada con formato HH:MM:SS.
Este ejercicio me ayudó a practicar validación de datos y cómo manejar correctamente los límites del tiempo.

### EJERCICIO 21

En este ejercicio trabajé con el concepto de números amigos.
La idea era pedirle al usuario dos números y luego calcular la suma de los divisores propios de cada uno.
Para eso hice una función que recorre todos los posibles divisores y va sumando los que realmente dividen al número.
Después comparé:

- si la suma de los divisores del primer número es igual al segundo
- y si la suma del segundo es igual al primero

Si ambas condiciones se cumplen, entonces los números son amigos.
Este ejercicio me sirvió para practicar funciones, ciclos y cómo analizar divisores.

### EJERCICIO 22

En este ejercicio me tocó calcular cuántos caminos hay desde la esquina superior izquierda hasta la inferior derecha en una cuadrícula de N x M.
La condición es que solo se puede mover hacia dos lados: derecha o abajo.

La idea principal es entender que este problema se puede resolver con lógica combinatoria o recursión.
La cantidad de caminos depende de cómo se combinan los movimientos necesarios para llegar al final.

La lógica del ejercicio es pensar en cada posible ruta como una combinación de movimientos, así que practiqué razonamiento lógico y estructuras recursivas.

### EJERCICIO 23

Aquí simulé la fila de un banco o una tienda.
Lo importante era que cada cliente tuviera un tiempo de atención aleatorio, y que yo pudiera calcular:

- el tiempo total que duró atender a todos

- y el tiempo promedio por cliente

Para hacerlo, usé un bucle que va representando a cada cliente y sumando su tiempo de atención.
También usé acumuladores para llevar el total del tiempo y luego dividirlo entre la cantidad de clientes.
Este ejercicio me ayudó a entender cómo funcionan las colas y cómo se manejan tiempos de espera dentro de un proceso.

### EJERCICIO 24

En este ejercicio programé una versión sencilla del juego del ahorcado.
Primero, el programa escoge una palabra secreta al azar.
Luego el usuario va intentando adivinarla letra por letra

- El juego termina cuando:
- el usuario adivina toda la palabra, o

se queda sin intentos
Para esto usé cadenas, bucles y condicionales.
También tuve que controlar el estado del juego, por ejemplo, las letras acertadas, los intentos fallidos y si todavía faltan letras por descubrir.
Este ejercicio me ayudó a practicar bastante el manejo de cadenas y la lógica de juegos paso a paso.

### EJERCICIO 25

En este ejercicio construí un pequeño sistema para manejar tareas usando clases y listas.
Primero creé la clase Tarea, donde cada tarea tiene tres cosas importantes:
- un nombre,
- una prioridad,
- y un estado que indica si está completada o no.
Al iniciar una tarea nueva, su estado siempre queda en “no completada”.
También agregué un método para marcar la tarea como completada cuando el usuario lo decida.
Después hice la clase Planificador, que es la que administra todas las tareas.
Aquí trabajé con una lista donde se van guardando todas las tareas creadas.
El planificador permite:
- agregar nuevas tareas,
- buscar una tarea por nombre para marcarla como completada,
- y listar tanto las tareas pendientes como las ya finalizadas.
Para listar las tareas, lo que hice fue recorrer la lista completa y filtrar dependiendo del estado de cada una.

