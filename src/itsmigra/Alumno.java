/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itsmigra;

/**
 *
 * @author lizi241002
 */
public class Alumno implements Evaluar, Socializar {
    
     @Override
    public void evalua() {
        System.out.println("El alumno evalúa al maestro");
    }
    
    @Override
    public void socializa() {
        System.out.println("El alumno socializa con sus compañeros y maestros");
    }

    
}
