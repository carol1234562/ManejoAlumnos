/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author hanks
 */
public class Alumno {
    //EJERCICIO 1: Implementa una clase llamada "Alumno" que representará a cada alumno y
//contendrá los siguientes atributos:
//Nombre: String
//Apellido: String
// Edad: int
// Curso: String
// Dni: String
    //siempre inicializar los valores 

    private String Nombre = null ; 
    private String Apellido = null ; 
    private int Edad = 0 ; 
    private String Curso = null ; 
    private String dni = null; 
    
    // constructor 

    public Alumno(String Nombre, String Apellido, int Edad, String Curso, String dni) {
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Edad = Edad;
        this.Curso = Curso;
        this.dni = dni;
    }
//obtenemos y modificamos el dni 
//ya que solo nos interesa el dni 

    public String getdni() {
        return dni;
    }

    public void setDNI(String dni) {
        this.dni = dni;
    }
    
    public String getNombre() { return Nombre; }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public void setEdad(int Edad) {
        this.Edad = Edad;
    }

    public void setCurso(String Curso) {
        this.Curso = Curso;
    }
    
    public String getApellido() { return Apellido; }
    public int getEdad() { return Edad; }
    public String getCurso() { return Curso; }

    @Override
    public String toString() {
        return
                "" + Nombre +
                "," + Apellido +
                "," + Edad +
                "," + Curso +
                "," + dni +
                ' ';
    }
    public String obtenerFicha() {
        return String.format("DNI: %s | %s %s | Edad: %d | Curso: %s", 
                dni, Nombre, Apellido, Edad, Curso);
    }
    
    
}
