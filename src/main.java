
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class main {

    public static int obtenerNuevaID(List lista){
        int id = lista.size();
        return id + 1;
    }

public static void main(String[] args){
    //Decalaraciones importantes
    List<Estudiante> estudiantes = new ArrayList<>();
    Scanner scannNums = new Scanner(System.in);
    Scanner scannStrings = new Scanner(System.in);
    int opcion;
    int opcion1;
    //Muesto el menú:
    do{
        System.out.println("-----Menú de usuario-----");
        System.out.println("1- Registrar Estudiante.");
        System.out.println("2- Listar Estudiantes.");
        System.out.println("3- Buscar estudiante por id.");
        System.out.println("4- Mostrar estudiante con mejor promedio.");
        System.out.println("5- Salir.");
        opcion = scannNums.nextInt();
        switch (opcion){
            case 1:{
                do {
                    System.out.println("----Registro de estudiante----");
                        System.out.println("-Ingrese el nombre del estudiante:");
                        String nombre = scannStrings.nextLine();
                        System.out.println("-Ingrese la carrera del estudiante:");
                        String carrera = scannStrings.nextLine();
                        System.out.println("-Ingrese el promedio del estudiante:");
                        Double promedio = scannNums.nextDouble();
                        int id = obtenerNuevaID(estudiantes);
                        estudiantes.add(new Estudiante(id, nombre, carrera, promedio));
                    System.out.println("¿Desea registrar otro estudiante?");
                    System.out.println("1- Si");
                    System.out.println("2- No");
                    opcion1 = scannNums.nextInt();
                    switch (opcion1){
                        case 1:
                            break;
                        case 2:
                            System.out.println("Regresando al menú principal...");
                            opcion1 = 3;
                            break;
                        default:
                            System.out.println("Opcion incorrecta, vuelva a intentarlo.");
                            System.out.println("¿Desea registrar otro estudiante?");
                            System.out.println("1- Si");
                            System.out.println("2- No");
                            opcion1 = scannNums.nextInt();
                            break;
                    }
                }while(opcion1 != 3);
                break;
            }
            case 2:{
                System.out.println("----Listado de estudiantes----");
                for(Estudiante estudiante : estudiantes){
                    System.out.println(estudiante.toString());
                }
                break;
            }
            case 3:{
                int id;
                boolean existeEstudiante = false;
                Estudiante estudianteResultado = new Estudiante();
                System.out.println("----Buscar estudiante por ID----");
                System.out.println("Ingrese el Id del estudiante a buscar:");
                id = scannNums.nextInt();
                for(Estudiante estud : estudiantes){
                    if(estud.getId() == id){
                        System.out.println("Estudiante encontrado:");
                        existeEstudiante = true;
                        estudianteResultado = estud;
                        break;
                    }
                }
                if(existeEstudiante){
                    System.out.println(estudianteResultado.toString());
                    break;
                }
                else {
                    System.out.println("No hay estudiante registrado con esta id.");
                }
                break;
            }
            case 4:{
                double promedio;
            }
        }

    }while(opcion != 6);

}
}
