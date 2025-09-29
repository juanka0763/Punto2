/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
/**
 *
 * @author juank
 */
public class Contador {
    private int numero;
    public Contador(int numero){
        this.numero=numero;
    }
    public String digitos(){
        int n =0;
        if (numero<0){numero=-numero;}
        while (numero>0){
           numero = numero/10;
            n++;
        }
        return "Su numero tiene: "+ n + " digitos";
    }
}
