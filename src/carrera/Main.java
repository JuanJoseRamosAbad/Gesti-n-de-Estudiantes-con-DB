/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrera;

import java.util.Scanner; 

/**
 *
 * @author LENOVO
 */
public class Main {
     
    public static void main(String[] args) {
        EstudianteDAO dao = new EstudianteDAO();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE CONTROL ESCOLAR =====");
            System.out.println("1. Registrar nuevo estudiante");
            System.out.println("2. Eliminar estudiante");
            System.out.println("3. Buscar estudiante por matrícula");
            System.out.println("4. Asignar carrera a estudiante");
            System.out.println("5. Registrar calificación");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matricula = sc.nextLine();
                    System.out.print("ID de la carrera: ");
                    int carreraId = sc.nextInt();
                    
                    Estudiante nuevo = new Estudiante(0, nombre, matricula, carreraId);
                    if (dao.insertarEstudiante(nuevo)) {
                        System.out.println("¡Estudiante registrado exitosamente!");
                    }
                    break;

                case 2:
                    System.out.print("ID del estudiante a eliminar: ");
                    int idEliminar = sc.nextInt();
                    if (dao.eliminarEstudiante(idEliminar)) {
                        System.out.println("Estudiante eliminado correctamente.");
                    } else {
                        System.out.println("No se pudo eliminar el estudiante.");
                    }
                    break;

                case 3:
                    System.out.print("Introduce la matrícula a buscar: ");
                    String matBuscar = sc.nextLine();
                    dao.buscarEstudiantePorMatricula(matBuscar);
                    break;

                case 4:
                    System.out.print("ID del estudiante: ");
                    int idEst = sc.nextInt();
                    System.out.print("Nuevo ID de carrera: ");
                    int idCar = sc.nextInt();
                    if (dao.asignarCarrera(idEst, idCar)) {
                        System.out.println("Carrera actualizada correctamente.");
                    }
                    break;

                case 5:
                    System.out.print("ID del estudiante: ");
                    int idE = sc.nextInt();
                    System.out.print("ID de la materia: ");
                    int idM = sc.nextInt();
                    System.out.print("Calificación: ");
                    double cal = sc.nextDouble();
                    if (dao.registrarCalificacion(idE, idM, cal)) {
                        System.out.println("Calificación guardada.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 6);
        
        sc.close();
    }
}