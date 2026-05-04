class MobilOperasional extends Kendaraan {

    MobilOperasional(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println(nama + " digunakan untuk keperluan operasional kampus.");
    }

    void info() {
        System.out.println("Mobil Operasional: " + nama + ", Kapasitas: " + kapasitas);
    }
}