/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Constructor;

import Model.Alumno;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author hanks
 */
public class GestorAlumnos {

    //definimos una constante 
    //registro.txt viene a ser nuestro archivo, o nuestro disco duro 
    //tenerlo muy en cuenta aya que aqui guardaremos nuestros datos
    //generaremos un arraylist 
    private List<Alumno> ListarAlumnos;
    private static final String Archivo = "registro.txt";
    Scanner sc = new Scanner(System.in);

    public GestorAlumnos() {
        this.ListarAlumnos = new ArrayList<>();
        cargarDatosArchivo();
        // Cargamos lo que haya en el TXT al iniciar
    }

    public List<Alumno> getListaAlumnos() {
        return ListarAlumnos;
    }

    private void cargarDatosArchivo() {
        File archivo = new File(Archivo);
        if (!archivo.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    Alumno al = new Alumno(
                            datos[0],
                            datos[1],
                            Integer.parseInt(datos[2]),
                            datos[3],
                            datos[4]
                    );
                    ListarAlumnos.add(al);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar datos: " + e.getMessage());
        }
    }

    //modo de buscar un DNI en nuestro programa
    public boolean existeDNI(String dniBuscado) {
        for (Alumno al : ListarAlumnos) {
            if (al.getdni().equals(dniBuscado)) {
                return true;
            }
        }
        return false;
//        File archivo = new File(Archivo);
//
//        // Si el archivo aún no existe, obviamente el DNI no está registrado
//        if (!archivo.exists()) {
//            return false;
//        }
//
//        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
//            String linea;
//            while ((linea = br.readLine()) != null) {
//                // Importante: si guardas toda la info del alumno en una línea,
//                // debes buscar el DNI dentro de esa línea.
//                if (linea.contains(dniBuscado)) {
//                    return true;
//                }
//            }
//        } catch (IOException e) {
//            // Ya no debería entrar aquí por "archivo no encontrado"
//            System.err.println("Error al leer el archivo: ");
//        }
//        return false;
    }

    //agregar alumno 
    public void agregarAlumno(Alumno alumno) {
        ListarAlumnos.add(alumno);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Archivo, true))) {
            bw.write(alumno.toString());
            bw.newLine();
            System.out.println("Alumno Registrado");
        } catch (IOException e) {
            System.err.println("Error al escribir...");
        }

    }

    //mostarr alumno 
    public void mostrarAlumnos() {
        if (ListarAlumnos.isEmpty()) {
            System.err.println("No hay alumnos registrados en el sistema.");
            return;

        }
        System.out.println("================================");
        System.out.println("LISTA DE ALUMNOS (Memoria)");
        System.out.println("================================");
        for (Alumno al : ListarAlumnos) {
            System.out.println(al.toString());
        }

        System.out.println("================================");
        System.out.println("Total: " + ListarAlumnos.size() + " alumnos.");
    }
//        File archivo = new File(Archivo);
//
//        if (!archivo.exists()) {
//            System.err.println("No hay alumnos registrados");
//            return;
//        }
//        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
//            String linea;
//            System.out.println("================================");
//            System.out.println("LISTA ALUMNOS");
//            System.out.println("================================");
//            while ((linea = br.readLine()) != null) {
//                System.out.println(linea);
//            }
//            System.out.println("================================");
//        } catch (IOException e) {
//            System.err.println("Error al leer...");
//        }
//    }

    public void buscarAlumno() {
        System.out.println("Ingrese el DNI del alumno: ");
        String dniBuscar = sc.nextLine();
        boolean encontrado = false;
        System.out.println("buscando alumno:");
        for (Alumno al : ListarAlumnos) {
          String salida = al.getdni().equals(dniBuscar)? "Alumno encontrado":  "DNI no encontrado." ;
            System.out.println(salida);
//            if (al.getdni().equals(dniBuscar)) { 
//                System.out.println("Alumno encontrado:");
                System.out.println(al.toString());
                encontrado = true;
                break;
//            } else {
//                System.err.println("DNI no encontrado."); 
//                return;
//            }
        }
    }
       
//        File archivo = new File(Archivo);
//
//        if (!archivo.exists()) {
//            System.err.println("No hay alumnos registrados");
//            return;
//        }
//        System.out.println("Ingrese el DNI del alumno: ");
//        String dniBuscar = sc.nextLine();
//        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
//            String linea;
//
//            boolean encontrado = false;
//            while ((linea = br.readLine()) != null) {
//                if (linea.contains(dniBuscar)) {
//                    System.out.println("Alumno encontrado");
//                    System.out.println(linea);
//                    encontrado = true;
//                    break;
//                }
//            }
//            if (!encontrado) {
//                System.err.println("DNI no encontrado, intrduzca nuevamente los datos");
//                return;
//            }
//        } catch (IOException e) {
//            System.err.println("Error al leer...");
//        }

    

    public void guardarTodo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(Archivo))) {
            for (Alumno al : ListarAlumnos) {
                bw.write(al.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al actualizar archivo. ");
        }
    }

    public void eliminarAlumno() {
        System.out.println("Ingrese el DNI del alumno a eliminar: ");
        String dniEliminar = sc.nextLine();

        // 1. Buscamos al alumno en la lista de memoria
        Alumno alumnoEncontrado = null;
        for (Alumno al : ListarAlumnos) {
            if (al.getdni().equals(dniEliminar)) {
                alumnoEncontrado = al;
                break;
            }
        }

        // 2. Si existe, procedemos
        if (alumnoEncontrado != null) {
            System.out.println("Alumno: " + alumnoEncontrado.getNombre() + " encontrado. ¿Eliminar? (YES/NO)");
            if (sc.nextLine().equalsIgnoreCase("YES")) {

                // BORRAMOS DE LA LISTA (MEMORIA)
                ListarAlumnos.remove(alumnoEncontrado);

                // BORRAMOS DEL ARCHIVO (SOBRESCRIBIENDO)
                guardarTodo();

                System.out.println("Eliminado correctamente.");
            }
        } else {
            System.err.println("No se encontró ningún alumno con ese DNI.");
        }
    }
//        File archivo = new File(Archivo);
//
//        if (!archivo.exists()) {
//            System.err.println("Registros no encontrados");
//            return;
//        }
//
//        System.out.println("Ingrese el DNI que del alumno: ");
//        String dniEliminar = sc.nextLine();
//
//        if (existeDNI(dniEliminar)) {
//            System.out.println("DNI encontrado, seguro que desea continuar con la accion: (YES/NO)");
//            String ans = sc.nextLine();
//
//            if (ans.equalsIgnoreCase("YES")) {
//                File archivoTemporal = new File("temporal.txt");
//                boolean encontrado = false;
//
//                try (BufferedReader br = new BufferedReader(new FileReader(archivo)); BufferedWriter bw = new BufferedWriter(new FileWriter(archivoTemporal))) {
//
//                    String linea;
//                    while ((linea = br.readLine()) != null) {
//                        if (!linea.contains(dniEliminar)) {
//                            bw.write(linea);
//                            bw.newLine();
//                        } else {
//                            encontrado = true;
//                        }
//                    }
//                } catch (IOException e) {
//                    System.err.println("Error al leer...");
//                    return;
//                }
//                if (encontrado) {
//                    if (archivo.delete()) {
//                        archivoTemporal.renameTo(archivo);
//                        System.out.println("Alumno eliminado.");
//
//                    }
//
//                } else {
//                    System.err.println("Accion cancelada.");
//                }
//            }
//        } else {
//            System.err.println("DNI no encontrado");
//        }

}
