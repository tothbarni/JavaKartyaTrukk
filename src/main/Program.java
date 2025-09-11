package main;

import java.util.Scanner;

public class Main {
    static final Scanner SC = new Scanner(System.in);
    static String[] pakli = new String[22];

    public static void main(String[] args) {
        indito();
    }

    private static void indito() {
        osszeallit();
        
        for (int i = 0; i < 3; i++) {
            kirak();
            beker();
            kever();
        }
        
    }

    private static void osszeallit() {
        String[] szinek = {"P", "T", "Z", "M"};
        String[] ertekek = {"Ász", "Kir", "Fel", "X", "IX", "VIII"};

        int index = 0;

        for (String szin : szinek) {

            if (szin.equals("M")) {
                for (int i = 0; i < 3; i++) {
                    pakli[index++] = szin + "_" + ertekek[i];
                } 
            }else {
                for (String ertek : ertekek) {
                    pakli[index++] = szin + "_" + ertek;
                }    
            }
        }
    }
    
    private static void kirak() {
        for (int i = 0; i < pakli.length-1; i++) {
            System.out.print(pakli[i] + "\t");

            if ((i + 1) % 3 == 0) {
                System.out.println(); 
            }
        }
    }
    
    private static int beker() {
        boolean jo;
        int oszlop;
        do {
            System.out.println("\nMelyik oszlop (1-3): ");
            oszlop = SC.nextInt();
            jo = oszlop >= 1 && oszlop <= 3;
        } while (!jo);
        return oszlop;
    }

    private static void kever() {
        
    }
    
    private static void melyikVolt() {
        System.out.println("A gondolt lap: " + pakli[11]);
    }
}


