import base.Produk;

public class Main {
     
    public static void main(String[] args) {
        Produk p = new Produk("indomi goreng", "makanan",3500,100);

        System.out.println(p.getStok());
        // System.out.println(p.getHarga());
        // System.out.println(p.getKategori());
        // System.out.println(p.getNama());

        p.tampilInfo();
    }
}
