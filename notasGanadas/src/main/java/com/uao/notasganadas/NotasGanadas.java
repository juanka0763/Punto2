/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.notasganadas;
import javax.swing.JOptionPane;
import Modelo.Notas;
/**
 *
 * @author juank
 */
public class NotasGanadas {
 private static Notas[] notas = new Notas[5];
    public static void main(String[] args) {

        for (int i = 0; i < notas.length; i++) {
            float nota;
            
            do {
            nota = Float.parseFloat(JOptionPane.showInputDialog("Ingrese la "+ (i+1)+ " nota: "));
            if (nota>5 || nota<0){
                JOptionPane.showMessageDialog(null, "La nota debe ser entre 0 y 5");
            }
            notas[i] = new Notas(nota); 
            }while (nota>5 || nota<0);
        }
        JOptionPane.showInternalMessageDialog(null,Notas.cuantosGanan(notas));
    }
}
