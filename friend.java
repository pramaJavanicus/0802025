public class friend {
    String namaLengkap, sekolah;
    int umur;
    char jk;

    // Constructor 
    public friend(String n, String s, int i, char c) {
        namaLengkap = n;
        sekolah = s;
        umur = i;
        jk = c;
    }

    // Method cetak
    public void cetak() {
        System.out.println("Nama         : " + namaLengkap);
        System.out.println("Sekolah      : " + sekolah);
        System.out.println("Umur         : " + umur + " tahun");
        System.out.println("Jenis Kelamin: " + jk);
        System.out.println("-----------------------------");
    }
}
