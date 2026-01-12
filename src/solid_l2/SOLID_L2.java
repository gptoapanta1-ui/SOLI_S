/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solid_l2;

import java.util.Scanner;

/**
 *
 * @author Hp
 */
public class SOLID_L2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner sc = new Scanner(System.in);
     Personal personal = null;
        System.out.println("Ingrese una opcion:");
        System.out.println("OPCIONES");
        System.out.println("1. Secretaria");
        System.out.println("2. Instrctor");
        System.out.println("3. Auxiliar");
        int op= sc.nextInt();
        sc.nextLine();
        switch(op){
            
            case 1:
               personal= new Secretaria();break;
            case 2:
            personal= new Instructor();break;
            case 3:
                personal = new Auxiliar();break;
           
            case 4:
                default: System.out.println("Opcion no valida");
        }
       personal.ingresarPersonal();
        
        if(personal instanceof CalcularSalario cs){
            double total = cs.calcularSalario();
            System.out.println("Salario: $ " + total);
        }
         if(personal instanceof GurdarBD bd){
             bd.guardar();
         }
          if(personal instanceof MostrarDatos md){
             md.mostrar();
         }
    }
    
        
    }
    