
import java.util.Scanner;

public class jav {

    // Method luas persegi panjang
    static double luasPersegiPanjang(double panjang, double lebar) {
        return panjang * lebar;
    }

    // Method keliling persegi panjang
    static double kelilingPersegiPanjang(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    // Method Celcius ke Fahrenheit
    static double celciusKeFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    // Method Celcius ke Kelvin
    static double celciusKeKelvin(double c) {
        return c + 273.15;
    }

    // Method Celcius ke Reamur
    static double celciusKeReamur(double c) {
        return c * 4 / 5;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== PROGRAM METHOD JAVA =====");
        System.out.println("1. Luas dan Keliling Persegi Panjang");
        System.out.println("2. Konversi Suhu");

        System.out.print("Pilih menu: ");
        int menu = input.nextInt();

        switch (menu) {

            case 1:
                System.out.println("\n=== PERSEGI PANJANG ===");

                System.out.print("Masukkan panjang: ");
                double panjang = input.nextDouble();

                System.out.print("Masukkan lebar: ");
                double lebar = input.nextDouble();

                System.out.println("Luas = " +
                    luasPersegiPanjang(panjang, lebar));

                System.out.println("Keliling = " +
                    kelilingPersegiPanjang(panjang, lebar));
                break;

            case 2:
                System.out.println("\n=== KONVERSI SUHU ===");

                System.out.print("Masukkan suhu Celcius: ");
                double celcius = input.nextDouble();

                System.out.println("Fahrenheit = " +
                    celciusKeFahrenheit(celcius) + " F");

                System.out.println("Kelvin = " +
                    celciusKeKelvin(celcius) + " K");

                System.out.println("Reamur = " +
                    celciusKeReamur(celcius) + " R");
                break;

            default:
                System.out.println("Pilihan tidak tersedia!");
        }

        input.close();
    }
}
