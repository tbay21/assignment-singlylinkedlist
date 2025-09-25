public abstract class Pasien {
    private String nama = "";

    public void setNama(String n) {
        this.nama = n;
    }

    public String getNama() {
        return this.nama;
    }

    public abstract void mengobati();
}


    