import java.util.Scanner;

public class Contestadora {
    private Mensaje[] mensajes;

    public Contestadora () {
        this.mensajes = new Mensaje[10];
    }

    public Contestadora(int capacidad) {
        this.mensajes = new Mensaje[capacidad];
    }
    public void agregarMensaje(Mensaje nuevoMensaje){
        for (int i = 0; 1 < mensajes.length; i++){
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes[i] = nuevoMensaje;
                return;
            }
        }
        System.out.println ("La Contestadora esta llena");
    }

    public void escucharMensaje() {
        for(int i = mensajes.length - 1; i >= 0; i--) {
            if(mensajes[i] !=null && !mensajes[i].fueEscuchado()) {
                System.out.println("Mensaje: " + mensajes[i].escuchar());
                return;
            }
        }
        System.out.println("No hay mensajes sin escuchar");

    }

    public void escucharMensajes() {
        int contador = 0;
        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                contador++;
                System.out.println("Mensaje " + contador + ": " + mensajes[i].escuchar());
            }
        }
        if (contador == 0) {
            System.out.println("No hay mensajes");
        } else {
            System.out.println(contador + "mensajes(s) escuchados");
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        int opcion = 0;

        do {
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();  } else {
                scanner.nextLine();
                opcion = 0;
            }

            System.out.println();

            switch (opcion) {
                case 1:
                    System.out.print("Introduce Mensaje --> ");
                    String texto = scanner.nextLine();
                    contestadora.agregarMensaje(new Mensaje(texto));
                    System.out.println();
                    break;
                case 2:
                    contestadora.escucharMensaje();
                    System.out.println();
                    break;
                case 3:
                    contestadora.escucharMensajes();
                    System.out.println();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opción no válida\n");
                    break;
            }
        } while (opcion != 4);

        scanner.close();
    }
}






