public class KartuKredit extends MetodePembayaran implements InformasiPembayaran
{
    public KartuKredit(String namaAkun, double saldo) {
        super(namaAkun, saldo);
    }
    
    @Override
    public void prosesPembayaran(double jumlah) {
        // Kartu kredit boleh negatif (berhutang)
        System.out.println("Pembayaran dengan Kartu Kredit Sebesar: " + jumlah);
        saldo = saldo - jumlah;
        //setSaldo(getSaldo() - jumlah);
    }
    
    @Override
    public String getInfo() {
        return "Kartu Kredit - Akun: " + getNamaAkun() + ", Saldo: " + getSaldo();
    }
}