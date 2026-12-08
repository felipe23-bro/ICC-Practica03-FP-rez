# ICC-Practica03-FP-rez1 Contestadora
1.1 Objetivo
El objetivo de esta practica es que el alumno ejercite el trabajo con arreglos de objetos
mediante la creacion y manipulacion de los mismos en el desarrollo de un problema cuya
solucion requiere un arreglo de objetos.
1.2 Descripcion general
Escribe un programa que simule, de manera muy simple, una contestadora de telefono con
capacidad para 10 mensajes. Lo que debe hacer es guardar mensajes en ella, “leerlos” (es
decir, mostrarlos) en el orden en que se reciben y marcarlos como borrados.
1.3 Desarrollo
1. Crea el archivo Mensaje.java, en el directorio de trabajo para esta practica.
2. La clase Mensaje debe incluir lo siguientes:
(a) Crea el atributo del clase contenido que es una cadena donde se guardara el
contenido del mensaje
(b) Crea el atributo del clase escuchado que es un boleano que nos indicara si el
mensaje ya fue escuchado o no
(c) Crea un metodo constructor que reciba el contenido de un mensaje y que deje
el atributo escuchado en false.
(d) Crea los metodos constructores que necesites
(e) Crea los metodos inspectores o de acceso a los atributos mencionados
(f) Crea los metodos modificadores a los atributos mencionados.
(g) Crea el metodo escuchar(), este debe devolver una cadena que contiene el
cuerpo del mensaje y cambiar el valor del boleano escuchado a true
(h) Crea el metodo fueEscuchado(), este verifica el valor actual del boleano escuchado
3. Crea el archivo Contestadora.java, en el directorio de trabajo para esta practica.
4. La clase Contestadora debe incluir los siguientes metodos:
(a) Un constructor por omision, que cree una contestadora con capacidad para 10
mensajes.

(b) Un constructor que cree una contestadora con capacidad para los mensajes in-
dicados en el parametro.

(c) El metodo agregarMensaje que reciba un objeto Mensaje como parametro y lo
agregue a la contestadora en la primera casilla i que cumpla una de las siguientes
dos cosas:

• El mensaje almacenado en dicha casilla ya fue escuchado. Es decir, se
cumple que: mensaje[i].fueEscuchado() == true

• El mensaje almacenado en dicha casilla es nulo. Es decir, se cumple que:
mensaje[i] == null En caso de que no haya ningun espacio disponible en
la contestadora, el metodo debera de imprimir en pantalla:
La Contestadora esta llena!

(d) El metodo escucharMensaje() para mostrar en pantalla el mensaje mas re-
ciente que se tenga en la contestadora y no se haya escuchado. En caso de
que no haya mensajes sin escuchar debera indicarlo. Para escuchar un mensaje,

utilizar el metodo: mensaje.escuchar() de la clase Mensaje, recuerda que de-
spues de ejecutar el metodo escuchar(), se cumplira que
mensaje.fueEscuchado() == true

(e) El metodo escucharMensajes() para mostrar en pantalla los mensajes no nulos
de la contestadora y que no hayan sido escuchado. Igual que con el metodo del
punto anterior utilizar el metodo mensaje.escuchar() de la clase Mensaje para
escuchar cada mensaje. Al terminar de mostrar los mensajes debera indicar
cantidad de mensajes leıdos o, en caso de que la contestadora este vacıa, indicar
que no hay ningun mensaje. Este metodo debera producir resultados como los
siguientes:
• Para el caso en el que la contestadora no esta vacıa:

Mensaje 1: Hola, como has estado?
Mensaje 2: Hablaba para saludarte, soy tu mami.
Mensaje 3: Buenas tardes, me llamo Juan.
3 mensaje(s) escuchados

• Para el caso en el que la contestadora esta vacıa:
No hay mensajes
(f) Un metodo main con el funcionamiento de la contestadora. Al ejecutar la clase
Contestadora se deber ́a mostrar en pantalla algo similar a lo que se muestra a
continuacion:
>java Contestadora

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3
No hay Mensajes

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1
Introduce Mensaje --> Hola, muy Buenas Tardes.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1
Introduce Mensaje --> Que tal, hablaba solamente para saludarte. Besos.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1
Introduce Mensaje --> Saludos, te hablo luego.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1
Introduce Mensaje --> Que tal.

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3

Mensaje 1: Hola, muy Buenas Tardes.
Mensaje 2: Que tal, hablaba solamente para saludarte. Besos.
Mensaje 3: Saludos, te hablo luego.
Mensaje 4: Que tal.
4 mensaje(s) escuchados

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3
No hay Mensajes

Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 4
