class SepedaListrik extends Kendaraan {

    SepedaListrik(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println(nama + " bergerak dengan listrik secara ramah lingkungan.");
    }

    void info() {
        System.out.println("Sepeda Listrik: " + nama + ", Kapasitas: " + kapasitas);
    }
}