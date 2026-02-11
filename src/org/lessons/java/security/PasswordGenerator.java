package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args){
        
        String nome = "Pinco";
        String cognome = "Pallo";
        String colorePreferito = "magenta";
        int dataDiNascita = 12+05+1994;


        Scanner in = new Scanner(System.in);

        System.out.println("La password generata è:" + nome + "-" + cognome + "-" + colorePreferito + "-" + dataDiNascita);




    }
}
