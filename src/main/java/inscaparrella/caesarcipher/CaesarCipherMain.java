package inscaparrella.caesarcipher;
import java.util.Scanner;

public class CaesarCipherMain {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option, code, nmodul;
        char exit, letter;
        boolean is_letter, running = true;
        String plain_text, coded_text;
        int key;
        do {
            System.out.print("""
                    Selecciona una opció
                    Opcio 0: Sortir
                    Opcio 1: xifrar un text
                    Opcio 2: desxifrar un text
                    
                    : """);

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 0:
                    System.out.print("Estas segur que vols sortir? (y/n): ");
                    exit = scanner.next().charAt(0);
                    if (exit == 'y' || exit == 'Y') {
                        System.out.print("Sortint...");
                        running = false;
                    }
                    break;

                case 1:
                    System.out.print("Introdueix una clau dins del rang (1-25) inclosos: ");
                    do {
                        key = scanner.nextInt();
                        scanner.nextLine();
                    } while (key < 1 || key > 25);

                    System.out.println("La cadena sol pot contenir caracters de la a - z i numeros 0 - 9 (alfanumeric). ");
                    System.out.print("Escriu la clau que vols xifrar: ");

                    do {
                        plain_text = scanner.nextLine();
                        plain_text = plain_text.toLowerCase().replace("\s","");
                        if (!plain_text.matches("[A-Za-z0-9]+")) {
                            System.out.println("No es pot xifrar la cadena introduida, no compleix amb les normes.");
                        }
                    } while (!plain_text.matches("[A-Za-z0-9]+"));

                    coded_text = "";

                    for (int i = 0; i < plain_text.length(); i++) {
                        code = plain_text.codePointAt(i);
                        is_letter = code >= 97 && code <= 122;

                        if (is_letter) {
                            code += key;
                            if (code > 122) {
                                code -= 26;
                            }
                            letter = (char) code;
                        } else {
                            nmodul = (key % 10) + 1;
                            code += nmodul;
                            if (code > 57) {
                                code -= 10;
                            }
                            letter = (char) code;

                        }
                        coded_text += letter;
                    }
                    System.out.println("Text xifrat: " + coded_text + "\n");
                    break;

                case 2:
                    System.out.print("Introdueix una clau dins del rang (1-25) inclosos: ");
                    do {
                        key = scanner.nextInt();
                        scanner.nextLine();
                    } while (key < 1 || key > 25);

                    System.out.println("La cadena sol pot contenir caracters de la a - z i numeros 0 - 9 (alfanumeric). ");
                    System.out.print("Escriu la clau que vols desxifrar: ");

                    do {
                        plain_text = scanner.nextLine();
                        plain_text = plain_text.toLowerCase().replace("\s","");
                        if (!plain_text.matches("[A-Za-z0-9]+")) {
                            System.out.println("No es pot desxifrar la cadena introduida, no compleix amb les normes.");
                        }
                    } while (!plain_text.matches("[A-Za-z0-9]+"));

                    coded_text = "";

                    for (int i = 0; i < plain_text.length(); i++) {
                        code = plain_text.codePointAt(i);
                        is_letter = code >= 97 && code <= 122;

                        if (is_letter) {
                            code -= key;
                            if (code < 97) {
                                code += 26;
                            }
                            letter = (char) code;
                        } else {
                            nmodul = (key % 10) + 1;
                            code -= nmodul;
                            if (code < 57) {
                                code += 10;
                            }
                            letter = (char) code;

                        }
                        coded_text += letter;
                    }
                    System.out.println("Text desxifrat: " + coded_text + "\n");
                    break;


                default:
                    System.out.println("Opció no vàlida.\n");
                    break;
            }
        } while (running);
    }
}