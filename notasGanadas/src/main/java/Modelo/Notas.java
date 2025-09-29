/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juank
 */
public class Notas {

    private float nota;

    public Notas(float nota) {
        this.nota = nota;
    }
public float getNota(){
    return nota;
}
    public static String cuantosGanan(Notas[] nota) {
        int contador =0;
        for( Notas n : nota){
            if(n.getNota()>=3f){
                contador ++;
            }
        
        }
        return "Ganaron: " + contador;
    }
}
