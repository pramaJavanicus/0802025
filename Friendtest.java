public class Friendtest {
    public static void main(String[] args) {
        String n, s;
        int i;
        char c;

        n = "Sinatrya Adjie Rama";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'L';
        friend rama = new friend(n, s, i, c);
        n = "Muhammad Amzar Amizan";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'L';
        friend amzar = new friend(n, s, i, c);

        n = "Samuel Christian";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'L';
        friend samuel = new friend(n, s, i, c);

        n = "Noach Zefanya Putri";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'L';
        friend noach = new friend(n, s, i, c);

        n = "Anggun Ayuning Tyas";
        s = "SMK Telkom Malang";
        i = 15;
        c = 'P';
        friend anggun = new friend(n, s, i, c);

        rama.cetak();
        amzar.cetak();
        samuel.cetak();
        noach.cetak();
        anggun.cetak();
    }
}
