/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itsmigra;

/**
 *
 * @author lizi241002
 */
public class Coordinador implements Coordinar, Socializar {
    
     @Override
    public void cordina() {
        System.out.println("El coordinador lleva el control");
    }
    
    @Override
    public void socializa() {
        System.out.println("El coordinador socializa con alumnos y docentes");
    }

    
}
