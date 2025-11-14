import java.util.Scanner;
public class RegistroDeHospital {

    boolean[][] camas = new boolean[3][6];
    int[] camasOcupadasPorPiso = new int[3];
    
    public static void main(String[] args) {

        RegistroDeHospital registro = new RegistroDeHospital();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        while (opcion != 7) {
            System.out.println("=== MENÚ DE REGISTRO DE HOSPITAL ===");
            System.out.println("1. Mostrar mapa de camas");
            System.out.println("2. Calcular camas disponibles");
            System.out.println("3. Calcular camas ocupadas por piso");
            System.out.println("4. Piso con mayor disponibilidad de camas");
            System.out.println("5. Buscar estado de una cama");
            System.out.println("6. Cambiar estado de una cama");
            System.out.println("7. Salir");

            System.out.print("Seleccione una opción (1-7): ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    registro.mostrarMapaCamas();
                    break;
                case 2:
                    int disponibles = registro.calcularCamasDisponibles();
                    System.out.println("Camas disponibles: " + disponibles);
                    break;
                case 3:
                    registro.calcularCamasOcupadasPorPiso();
                    for (int i = 0; i < registro.camasOcupadasPorPiso.length; i++) {
                        System.out.println("Piso " + (i + 1) + ": " + registro.camasOcupadasPorPiso[i] + " camas ocupadas");
                    }
                    break;
                case 4:
                    int piso = registro.pisoConMayorDisponibilidad();
                    System.out.println("Piso con mayor disponibilidad de camas: Piso " + piso);
                    break;
                case 5:
                    System.out.print("Ingrese el piso (1-3): ");
                    int pisoConsulta = sc.nextInt();
                    System.out.print("Ingrese el número de cama (1-6): ");
                    int camaConsulta = sc.nextInt();
                    String estado = registro.estadoCama(pisoConsulta, camaConsulta);
                    System.out.println(estado);
                    break;
                case 6:
                    System.out.print("Ingrese el piso (1-3): ");
                    int pisoCambio = sc.nextInt();
                    System.out.print("Ingrese el número de cama (1-6): ");
                    int camaCambio = sc.nextInt();
                    System.out.print("Ingrese el nuevo estado (1 para ocupada, 0 para libre): ");
                    int estadoInt = sc.nextInt();
                    boolean nuevoEstado = (estadoInt == 1);
                    registro.cambiarEstadoCama(pisoCambio, camaCambio, nuevoEstado);
                    System.out.println("Estado de la cama actualizado.");
                    break;
                case 7:
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
        sc.close();       
    }
    
    //mostrar un mapa de las camas
    public void mostrarMapaCamas() {
        System.out.println("Mapa de camas (Ocupada: X, Libre: O):");
        for (int i = 0; i < camas.length; i++) {
            System.out.print("Piso " + (i + 1) + ": ");
            for (int j = 0; j < camas[i].length; j++) {
                if (camas[i][j]) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }
    //metodo para calcular camas disponibles en el hospital
    public int calcularCamasDisponibles() {
        int camasDisponibles = 0;
        for (int i = 0; i < camas.length; i++) {
            for (int j = 0; j < camas[i].length; j++) {
                if (!camas[i][j]) {
                    camasDisponibles++;
                }
            }
        }
        return camasDisponibles;
    }
    //metodo para calcular las camas ocupadas por piso
    public void calcularCamasOcupadasPorPiso() {
        for (int i = 0; i < camas.length; i++) {
            int contador = 0;
            for (int j = 0; j < camas[i].length; j++) {
                if (camas[i][j]) {
                    contador++;
                }
            }
            camasOcupadasPorPiso[i] = contador;
        }
    }
    //metodo para calcular el piso con mayor disponibilidad de camas
    public int pisoConMayorDisponibilidad() {
        int pisoMayorDisponibilidad = 0;
        int maxCamasLibres = 0;
        for (int i = 0; i < camas.length; i++) {
            int camasLibres = 0;
            for (int j = 0; j < camas[i].length; j++) {
                if (!camas[i][j]) {
                    camasLibres++;
                }
            }
            if (camasLibres > maxCamasLibres) {
                maxCamasLibres = camasLibres;
                pisoMayorDisponibilidad = i;
            }
        }
        return pisoMayorDisponibilidad + 1; 
    }

    //buscar cama ingresando piso y numero de cama e indicar si esta ocupada o libre

    public String estadoCama(int piso, int numeroCama) {
        if (piso < 1 || piso > 3 || numeroCama < 1 || numeroCama > 6) {
            return "Piso o número de cama inválido.";
        }
        if (camas[piso - 1][numeroCama - 1]) {
            return "La cama está ocupada.";
        } else {
            return "La cama está libre.";
        }
    }

    //cambiar estado de una cama (ocupada o libre)

    public void cambiarEstadoCama(int piso, int numeroCama, boolean estado) {
        if (piso < 1 || piso > 3 || numeroCama < 1 || numeroCama > 6) {
            System.out.println("Piso o número de cama inválido.");
            return;
        }
        camas[piso - 1][numeroCama - 1] = estado;
    }    
}


