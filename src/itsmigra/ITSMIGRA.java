/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package itsmigra;

/**
 *
 * @author lizi241002
 */
public class ITSMIGRA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Alumno a = new Alumno();
    a.socializa();
    a.evalua();
       
       
    System.out.println("-------------------------------------");
        
    Coordinador c = new Coordinador();
    c.cordina();
    c.socializa(); 
    
    
    System.out.println("-------------------------------------");
        
    Docente d = new Docente();
    d.evalua(); 
    d.socializa();
    
    }
}    
  
   
    
