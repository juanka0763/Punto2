/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.digitosnumeros;
import javax.swing.JOptionPane;
import Modelo.Contador;
/**
 *
 * @author juank
 */
public class DigitosNumeros {

    public static void main(String[] args) {
        int num = Integer.parseInt(JOptionPane.showInputDialog("Dame un numero: "));
        Contador Digito = new Contador(num);
        JOptionPane.showMessageDialog(null, Digito.digitos());
    }
}
