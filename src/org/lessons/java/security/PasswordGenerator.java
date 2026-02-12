package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args){
        
        String firstName;
        String lastName;
        String favColor;
        int birthDay;
        int birtMonth;
        int birthYear;

       

        Scanner input = new Scanner(System.in);
        System.out.println("Inserisci il tuo nome:");
        firstName = input.nextLine();
        System.out.println("Inserisci il tuo cognome:");
        lastName = input.nextLine();
        System.out.println("Inserisci il tuo colore preferito:");
        favColor = input.nextLine();
        
        //System.out.println("La password generata è:" + firstName + "-" + lastName + "-" + favColor);
        
        System.out.println("Inserisci il giorno della tua data di nascita:");
        birthDay = input.nextInt();
        //System.out.println(birthDay);
        System.out.println("Inserisci il mese della tua data di nascita:");
        birtMonth = input.nextInt();
        //System.out.println(birtMonth);
        System.out.println("Inserisci l'anno della tua data di nascita:");
        birthYear = input.nextInt();
        //System.out.println(birthYear);

        int sumDate = birthDay + birtMonth + birthYear;

        System.out.println("La password generata è:" + firstName + "-" + lastName + "-" + favColor + "-" + sumDate);

    }
}
