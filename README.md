Instructivo completo
Simulador de Máquina de Turing 
1. Descripción del programa
Aplicación Java con interfaz Swing que simula una Máquina de Turing determinística.
Permite:
•	Ingresar una cadena de entrada.
•	Ver la cinta con la posición del cabezal.
•	Ejecutar la simulación paso a paso o automática.
•	Ver el estado en cada paso y el veredicto final (ACEPTADA / RECHAZADA).
Incluye 10 expresiones preconfiguradas en RegexValidator con descripción y ejemplos.
Principales clases:
•	TuringMachine: motor de simulación (estados, transiciones, step/run, aceptación/rechazo).
•	Tape: cinta dinámica con símbolo blanco '_', lectura/escritura y movimiento del cabezal.
•	State, Transition: representación de estados y funciones de transición.
•	RegexValidator: catálogo de 10 regex + configuración de MT para cada índice.
•	TuringSimulator: GUI (entrada, selección de regex, controles, cinta, bitácora, resultado).
2. Instrucciones de instalación y ejecución
Requisitos
•	JDK 17+
•	SO: Windows / macOS / Linux
•	Dependencias: solo la librería estándar de Java (Swing/AWT)
IDE 
•	Importa el proyecto como Java Project.
•	Señala org.example.TuringSimulator como Main class.
•	Ejecuta desde el IDE.

 

3. Ejemplo de ejecución (con capturas sugeridas)
Escenario 1 – Regex: (0|1)*101(0|1)*
1.	Abre la app.
2.	Selecciona la expresión “(0|1)101(0|1)” del combo.
3.	En Cadena de Entrada, escribe: 1101011.
4.	Presiona Cargar.
5.	Haz clic en Ejecutar Automático o ve con Paso a Paso.
6.	Observa:
o	Cinta: caracteres, índices y ^ bajo el cabezal moviéndose.
o	Estado de la Máquina: bitácora de pasos y estado actual (q0, q1, q2, …).
o	Resultado: al terminar, verás ✓ ACEPTADA (etiqueta en verde) y el registro en la bitácora.
Capturas (4 imágenes):
1.	Antes de iniciar: ventana con regex seleccionada y cadena cargada.
2.	Durante la ejecución: cinta con el cabezal en movimiento.
3.	Bitácora: estados avanzando (panel derecho).
4.	Resultado final: etiqueta ACEPTADA/RECHAZADA visible.
Escenario 2 – Regex: 0(0|1)*0
•	Cadena: 0110 → ACEPTADA
•	Cadena: 0111 → RECHAZADA (termina en 1)


4. Explicación de las expresiones regulares utilizadas
1.	(ab|ba)*
Repeticiones de los bloques ab o ba. Acepta "", ab, ba, abba, baba.
2.	0(0|1)*0
Binarias que empiezan y terminan en 0. Ej.: 00, 010, 0110.
3.	(a|b)*b(a|b)*b(a|b)*
Cadenas sobre {a,b} con al menos dos b. Ej.: bb, abb, aaabb.
4.	1*01*
Exactamente un 0 rodeado de unos (antes y/o después). Valen 0, 10, 01, 11011.
5.	(a|b|c)*ac(a|b|c)*
Contienen el patrón ac en algún lugar. Ej.: ac, bac, aabc, cbacb.
6.	(11|00)*
Concatenación de pares iguales (11 o 00). Acepta "", 11, 00, 1100, 0011.
7.	a*b*a*
Una sola b con cualquier cantidad de a antes y/o después. Ej.: b, ab, ba, aabaa.
8.	(a|b)*(aa|bb)(a|b)*
Contienen la subcadena aa o bb. Ej.: aa, bb, abba, baab.
9.	(0|1)*101(0|1)*
Binarias que contienen la subcadena 101. Ej.: 101, 0101, 11010.
10.	[^0]*0[^0]*0[^0]*
Cadenas (alfabeto general) con al menos dos ceros. En la demo se simula con 0 y a como “no-cero”.
