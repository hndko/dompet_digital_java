public abstract class MetodePembayaran
{
    private String namaAkun;
    protected double saldo;
    
    public MetodePembayaran(String namaAkun, double saldo) {
        this.namaAkun = namaAkun;
        setSaldo(saldo);
    }
    
    public String getNamaAkun() {
        return namaAkun;
    }
    
    public void setNamaAkun(String namaAkun) {
        this.namaAkun = namaAkun;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("Saldo tidak boleh negatif");                    
        }
        
        this.saldo = saldo;
    }
    
    public abstract void prosesPembayaran(double jumlah);
}
