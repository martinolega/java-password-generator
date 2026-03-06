package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        String nome, cognome, colore, password;
        int anno, mese, giorno, somma;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Scrivi il tuo nome");
        nome = scanner.nextLine();
        System.out.println("Scrivi il tuo cognome");
        cognome = scanner.nextLine();
        System.out.println("Scrivi il tuo colore preferito");
        colore = scanner.nextLine();
        System.out.println("Scrivi il tuo anno di nascita: ");
        anno = scanner.nextInt();
        System.out.println("Scrivi il numero che rappresenta il mese in cui sei nato: ");
        mese = scanner.nextInt();
        System.out.println("Scrivi il tuo giorno di nascita: ");
        giorno = scanner.nextInt();
        scanner.close();

        somma = anno + mese + giorno;

        password = String.join("-", nome, cognome, colore, String.valueOf(somma));
        System.out.println("Il nome è " + nome);
        System.out.println("Il cognome è " + cognome);
        System.out.println("Il tuo colore preferito è " + colore);
        System.out.println("Il numero è " + somma);
        System.out.println("La password è: " + password);
    }
}