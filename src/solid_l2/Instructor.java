/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_l2;

import java.util.Scanner;

/**
 *
 * @author Hp
 */
public class Instructor extends Personal implements CalcularSalario, GurdarBD,MostrarDatos{

    @Override
    public void ingresarPersonal() {
        Scanner sc = new Scanner(System.in);
    System.out.println("Ingresar el nombre del empeado: ");
         nombre =sc.nextLine();  
         System.out.println("Ingresar el nombre del la Empresa: ");
         nombreEmp =sc.nextLine();
         System.out.println("Ingrese las horas trabajadas");
         horasTrabajadas=sc.nextDouble();
         sc.nextLine();
    }

    @Override
    public double calcularSalario() {
     return horasTrabajadas *10;
    }

    @Override
    public void guardar() {
    System.out.println("Guardando en la BD");
    }

    @Override
    public void mostrar() {
    System.out.println("-----Reporte de Persona------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Empresa: " + nombreEmp);
        System.out.println("Salario: " + calcularSalario());
    }
    
}
