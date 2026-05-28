public class Ewallet extends MetodePembayaran implements InformasiPembayaran
{
    public Ewallet(String namaAkun, double saldo) {
        super(namaAkun, saldo);
    }
    
    @Override
    public void prosesPembayaran(double jumlah) {
        if (jumlah > getSaldo()) {
            System.out.println("Saldo tidak mencukupi untuk pembayaran");
        } else {
            System.out.println("Pembayaran dengan E-Wallet sebesar: " + jumlah);
            setSaldo(getSaldo() - jumlah);
        }
    }
    
    @Override
    public String getInfo() {
        return "E-Wallet - Akun: " + getNamaAkun() + ", Saldo: " + getSaldo();
    }
}
