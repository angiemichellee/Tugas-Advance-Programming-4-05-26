
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Kendaraan[] daftar = new Kendaraan[4];

        daftar[0] = new BusKampus("Bus Kampus A", 40);
        daftar[1] = new MobilOperasional("Mobil Dinas", 60);
        daftar[2] = new SepedaListrik("Sepeda Listrik", 25);

        // Anonymous class
        daftar[3] = new Kendaraan("Skuter Kampus", 30) {
            void bergerak() {
                System.out.println(nama + " bergerak fleksibel di area kampus.");
            }

            void info() {
                System.out.println("Skuter kampus (anonymous class).");
            }
        };

        // Loop polymorphism
        for (Kendaraan k : daftar) {
            k.info();
            k.bergerak();
            System.out.println();
        }

        // System.out.print("Tambah kendaraan (y/n)? ");
        // String inp = sc.nextLine();

        // if (inp.equalsIgnoreCase("y")) {
        //     System.out.println("Type Kendaraan: ");
        //     System.out.println("1. Bus");
        //     System.out.println("2. Mobil");
        //     System.out.println("3. Sepeda");
        //     System.out.print("Input: ");
        //     int inpt = sc.nextInt();
        //     sc.nextLine();

        //     switch (inpt) {
        //         case 1:
        //             System.out.print("Nama: ");
        //             String name = sc.nextLine();
        //             System.out.print("Kecepatan: ");
        //             int kecepatan = sc.nextInt();
        //             sc.nextLine();

        //             BusKampus newBus = new BusKampus(name, kecepatan);
        //             if (daftar[3] == null) {
        //                 daftar[3] = newBus;
        //             } else {
        //                 daftar[4] = newBus;
        //             }
        //             break;

        //         case 2:
        //             System.out.print("Nama: ");
        //             String name1 = sc.nextLine();
        //             System.out.print("Bagian: ");
        //             int kecepatan1 = sc.nextInt();

        //             MobilOperasional newMobil = new MobilOperasional(name1, kecepatan1);
        //             if (daftar[3] == null) {
        //                 daftar[3] = newMobil;
        //             } else {
        //                 daftar[4] = newMobil;
        //             }
        //             break;

        //         case 3:
        //             System.out.print("Nama: ");
        //             String name2 = sc.nextLine();
        //             System.out.print("Kecepatan: ");
        //             int kecepatan2 = sc.nextInt();
        //             sc.nextLine();

        //             SepedaListrik newSepeda = new SepedaListrik(name2, kecepatan2);
        //             if (daftar[3] == null) {
        //                 daftar[3] = newSepeda;
        //             } else {
        //                 daftar[4] = newSepeda;
        //             }
        //             break;

        //         default:
        //             throw new AssertionError();
        //     }
        // }
    }
}