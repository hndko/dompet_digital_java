public class Main
{
    public static void main(String[] args) {
        KartuKredit kartu = new KartuKredit("Andi", 100000);
        Ewallet dompet = new Ewallet("Budi", 50000);
        
        kartu.prosesPembayaran(150000); // Boleh negatif
        dompet.prosesPembayaran(60000); // Tidak boleh negatif dan harus di tolak
        
        System.out.println(kartu.getInfo());
        System.out.println(dompet.getInfo());
    }
}
