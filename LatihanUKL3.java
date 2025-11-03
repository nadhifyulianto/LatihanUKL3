package Latihan;

import java.util.Scanner;

public class LatihanUKL3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukan bilangan faktorial");
        int bilangan = input.nextInt();

        long jumlah = hitungFaktorial(bilangan);

        System.out.println("faktorial dari "+ bilangan + "adalah " +jumlah);
    }
    public static long hitungFaktorial(int bilangan) {
        long faktorial = 1;
        for (int i = 1; i <= bilangan; i++) {
            faktorial *= i;
        } 
        return faktorial;


    }
}
