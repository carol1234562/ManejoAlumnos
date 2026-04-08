/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Constructor.GestorAlumnos;
import Model.Alumno;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author hanks
 */
public class RegistroAlumnos {

    //registramos scanner a nivel general del codigo para que sea más limpio
    //static permite que puedas utilizarlo dentro del main 
    private static Scanner sc = new Scanner(System.in); 
    private static GestorAlumnos gestor = new GestorAlumnos();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        do {
            System.out.println("================================");

            System.out.println("Gestion de registro de alumnos");
            System.out.println("================================");

            System.out.println("1) agregar un nuevo alumno");
            System.out.println("2) mostrar lista de alumnos");
            System.out.println("3) eliminar alumno");
            System.out.println("4) buscar alumno (ingresar DNI) ");
            System.out.println("5) salir de programa");
            System.out.println("================================");

            System.out.println("Ingrese una opcion: ");
            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        System.out.println("Ingrese Nombre:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese Apellido: ");
                        String apell = sc.nextLine();
                        System.out.println("Ingrese Edad:");
                        int edad = sc.nextInt();
                        sc.nextLine();

                        String curs = "";                                                                                                                                                         
                        boolean cursoValido = false;

                        do {
                            System.out.println("Seleccione curso (programacion, arte, auxiliar):");
                            curs = sc.nextLine().toLowerCase().trim(); 

                            if (curs.equalsIgnoreCase("programacion") || curs.equalsIgnoreCase("arte") || curs.equalsIgnoreCase("auxiliar")) {
                                cursoValido = true;
                            } else {
                                System.out.println(">>> Error: Curso no válido. Intente de nuevo.");
                            }
                        } while (!cursoValido);

                        System.out.println("Ingrese DNI: ");
                        String sou = sc.nextLine();
                        if (gestor.existeDNI(sou)) {
                            System.err.println("Error: El DNI ya está registrado.");
                            break;
                        }
                        Alumno nuevoAlumno = new Alumno(nombre, apell, edad, curs, sou);
                        gestor.agregarAlumno(nuevoAlumno);
                        break;

                    case 2:
                        gestor.mostrarAlumnos();
                        break;
                    case 3:
                        gestor.eliminarAlumno();
                        break;
                    case 4:
                        gestor.buscarAlumno();
                        break;
                    case 5:
                        System.out.println("Cerrando aplicacion...");
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Opcion no valida");
            }
        } while (opcion != 5);
    }

}
