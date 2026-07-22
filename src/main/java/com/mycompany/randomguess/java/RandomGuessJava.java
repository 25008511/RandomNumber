/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.randomguess.java;
import javax.swing.JOptionPane;

/**
 *
 * @author lefam
 */
public class RandomGuessJava {

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null,"Think of a number between 1 and 10");
        int randomNumber = 1 + (int)(Math.random()*10);
        JOptionPane.showMessageDialog(null, "The number is " + randomNumber);
    }
}
