package inscaparrella.caesarcipher;

import java.util.Scanner;
//
public class CaesarCipherMain {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int option, code, common_code, counter = 0, indexP = 0, appears = 0, codeMax = 0, vuelta = 0;
        char exit, letter, correct;
        // char [] common_letters = {'e', 'a', 's', 'i', 'r'};
        String common_letters = "easir";
        boolean running = true;
        boolean validate;
        String plain_text, coded_text, cracked_text;
        int key;
        do {
            System.out.print("""
                    Selecciona una opció
                    Opcio 0: Sortir
                    Opcio 1: xifrar un text
                    Opcio 2: desxifrar un text
                    Opcio 3: Hackejar (admin only)
                    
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
                        code += key;
                        if (code > 122) {
                            code -= 26;
                        }
                        letter = (char) code;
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
                        if (!plain_text.matches("[a-z0-9]+")) {
                            System.out.println("No es pot desxifrar la cadena introduida, no compleix amb les normes.");
                        }
                    } while (!plain_text.matches("[A-Za-z0-9]+"));

                    /* Sense el matches:
                    do {
                        validate = true;
                        plain_text = scanner.nextLine().toLowerCase();

                        for (int i = 0; i < plain_text.length(); i++) {
                            code = plain_text.codePointAt(i);
                            if (!(code >= 97 && code <= 122)) {
                                validate = false;
                                break;
                            }
                        }

                        if (!validate) {
                            System.out.println("No es pot desxifrar la cadena introduida, no compleix amb les normes.");
                        }
                    } while (!validate);
                    */
                    coded_text = "";

                    for (int i = 0; i < plain_text.length(); i++) {
                        code = plain_text.codePointAt(i);
                        code -= key;
                        if (code < 97) {
                            code += 26;
                        }
                        letter = (char) code;
                        coded_text += letter;
                    }
                    System.out.println("Text desxifrat: " + coded_text + "\n");
                    break;

                case 3:
                    System.out.print("Intodueix el teu text xifrat: ");
                    coded_text = scanner.nextLine().toLowerCase();

                    for (int i = 0; i < coded_text.length(); i++) {
                        while (coded_text.indexOf(coded_text.charAt(i), indexP) != -1) {
                            counter++;
                            indexP = 1 + coded_text.indexOf(coded_text.charAt(i), indexP);
                        }
                        if (counter > appears) {
                            codeMax = coded_text.codePointAt(i);
                            appears = counter;
                        }
                    }

                    do {
                        cracked_text = "";
                        common_code = common_letters.codePointAt(vuelta);
                        key = Math.abs(common_code - codeMax);

                        for (int i = 0; i < coded_text.length(); i++) {
                            code = coded_text.codePointAt(i);
                            code -= key;
                            if (code < 97) {
                                code += 26;
                            }
                            letter = (char) code;
                            cracked_text += letter;
                        }

                        System.out.println("Desxifratge: " + cracked_text);

                        System.out.print("El text desxifrat es correcte? (y/n): ");
                        correct = scanner.next().charAt(0);
                        scanner.nextLine();
                        if (correct == 'y' || correct == 'Y') {
                        System.out.println("Text desxifrat correcte: " + cracked_text);
                        break;
                        } else {
                            System.out.println("No s'ha pogut trobar el text correcte");
                        }
                        vuelta++;

                    } while(vuelta < common_letters.length());
                    break;

                default:
                    System.out.println("Opció no vàlida.\n");
                    break;
            }
        } while (running);
    }
}
