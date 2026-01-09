import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class main {
    public static void main(String[] args) {
        Vista vista = new Vista();
        Modelo modelo = new Modelo();
        Controlador controlador = new Controlador(vista, modelo);
        controlador.iniciarPrograma();
    }
}

class Vista {
    Scanner input = new Scanner(System.in);

    public void iniciarVista () {
        System.out.print("""

                Menu:
                1. Agregar tarea
                2. Eliminar tarea
                3. Marcar tarea como completada
                4. Ver tareas pendientes
                5. Ver tareas completadas
                6. Ver proxima tarea
                7. Finalizar programa
                Opcion:\s""");
    }
    
    public String pedirDescripcion () {
        System.out.print("\nIngrese la descripcion de la tarea: ");
        String descripcion = input.nextLine();
        return descripcion;
    }

    public int pedirOpcion () {
        int opcion = input.nextInt();
        input.nextLine();
        return opcion;
    }
}

class Controlador {
    Modelo modelo = new Modelo();
    Vista vista = new Vista();
    
    public Controlador(Vista vista, Modelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
    }

    public void iniciarPrograma() {
        int opcion;
        do {
            vista.iniciarVista();
            opcion = vista.pedirOpcion();

            switch (opcion) {
                case 1:
                    modelo.agregarTarea(vista.pedirDescripcion());
                    System.out.println("\nTarea agregada.");
                    break;
                case 2:
                    if (modelo.tareas.isEmpty()) {
                        System.out.println("\nNo hay tareas para eliminar.");
                        break;
                    } else {
                        System.out.println("\nTareas:" );
                        modelo.mostrarTareasPendientes();
                        if (!modelo.eliminarTarea(vista.pedirDescripcion())) {
                            System.out.println("\nTarea no encontrada.");
                            break;
                        } else {
                            System.out.println("\nTarea eliminada.");
                            break;
                        }
                    } 
                case 3:
                    if (modelo.tareas.isEmpty()) {
                        System.out.println("\nNo hay tareas pendientes.");
                        break;
                    } else {
                        System.out.println("\nTareas Pendientes:");
                        modelo.mostrarTareasPendientes();
                        if (!modelo.marcarTareaCompletada(vista.pedirDescripcion())) {
                            System.out.println("\nTarea no encontrada.");
                            break;
                        }

                        System.out.println("\nTarea marcada como completada.");
                        break;
                    }
                case 4:
                    if (modelo.tareas.isEmpty()) {
                        System.out.println("\nNo hay tareas pendientes.");
                        break;
                    } else {
                        System.out.println("\nTareas pendientes:");
                        modelo.mostrarTareasPendientes();
                        break;
                    }
                    
                case 5:
                    if (modelo.tareasCompletadas.isEmpty()) {
                        System.out.println("\nNo hay tareas completadas.");
                        break;
                    } else {
                        System.out.println("\nTareas Completadas:");
                        modelo.mostrarTareasCompletadas();
                        break;
                    }
                    
                case 6:
                    try {
                        System.out.println("\nLa proxima tarea que tienes es:");
                        String proximaTarea = modelo.mostrarProximaTarea();
                        System.out.println(proximaTarea);
                        break;
                    } catch (Exception e) {
                        System.out.println("\nNo hay tareas pendientes.");
                        break;
                    }
                case 7:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("\nOpción no válida.");
            }
        } while (opcion != 7);
    }
}


class Modelo {
    Stack<String> tareas = new Stack<String>();
    Queue<String> tareasCompletadas = new LinkedList<String>();

    public void agregarTarea(String descripcion) {
        tareas.push(descripcion);
    }

    public boolean marcarTareaCompletada(String descripcion) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).equals(descripcion)) {
                tareas.remove(i);
                tareasCompletadas.offer(descripcion);
                return true;
            }
        }
        return false;
    }
    public boolean eliminarTarea(String descripcion) {
        if (tareas.contains(descripcion)) {
            tareas.remove(descripcion);
            return true;
        }
        return false;
    }

    public void mostrarTareasPendientes () {
        for (String tarea : tareas) {
            System.out.println(tarea);
        }
    }

    public String mostrarProximaTarea () {
        String proximaTarea = tareas.peek();
        return proximaTarea;
    }

    public void mostrarTareasCompletadas () {
        for (String tarea : tareasCompletadas) {
            System.out.println(tarea);
        }
    }    
}
