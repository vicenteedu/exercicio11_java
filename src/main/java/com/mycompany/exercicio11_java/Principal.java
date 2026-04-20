package com.mycompany.exercicio11_java;

import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        int a;
        a = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        if ((a %2)== 0){
        JOptionPane.showMessageDialog(null,"È múltiplo de 2 ! ");
    }else{
        JOptionPane.showMessageDialog(null,"Não é múltiplo de 2 ! ");
        }
    }
}
