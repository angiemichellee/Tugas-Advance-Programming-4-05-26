class BusKampus extends Kendaraan {

    BusKampus(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    void bergerak() {
        System.out.println(nama + " berjalan mengantar mahasiswa ke halte.");
    }

    void info() {
        System.out.println("Bus Kampus: " + nama + ", Kapasitas: " + kapasitas);
    }
}