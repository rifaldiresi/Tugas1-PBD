public class Main {

    // Daftar menu restoran
    static Menu[] menuList = {
        new Menu("Nasi Goreng", 15000, "Makanan"),
        new Menu("Ayam Bakar", 30000, "Makanan"),
        new Menu("Sate Ayam", 20000, "Makanan"),
        new Menu("Mie Ayam", 15000, "Makanan"),

        new Menu("Es Teh Manis", 8000, "Minuman"),
        new Menu("Air Mineral", 5000, "Minuman"),
        new Menu("Es Campur", 10000, "Minuman"),
        new Menu("Es Jeruk", 10000, "Minuman")
    };

    public static void main(String[] args) {

        // Tampilkan menu
        tampilkanMenu();

        // Contoh input pesanan (tanpa loop)
        String pesanan1 = "Nasi Goreng";
        int jumlah1 = 2;

        String pesanan2 = "Ayam Bakar";
        int jumlah2 = 2;

        String pesanan3 = "Es Teh Manis";
        int jumlah3 = 2;

        String pesanan4 = "Es Campur";
        int jumlah4 = 2;

        // Hitung total
        cetakStruk(pesanan1, jumlah1, pesanan2, jumlah2, pesanan3, jumlah3, pesanan4, jumlah4);
    }

    static void tampilkanMenu() {
        System.out.println("===== MENU MAKANAN =====");
        if (menuList[0].kategori.equals("Makanan")) System.out.println(menuList[0].nama + " - Rp " + menuList[0].harga);
        if (menuList[1].kategori.equals("Makanan")) System.out.println(menuList[1].nama + " - Rp " + menuList[1].harga);
        if (menuList[2].kategori.equals("Makanan")) System.out.println(menuList[2].nama + " - Rp " + menuList[2].harga);
        if (menuList[3].kategori.equals("Makanan")) System.out.println(menuList[3].nama + " - Rp " + menuList[3].harga);

        System.out.println("\n===== MENU MINUMAN =====");
        if (menuList[4].kategori.equals("Minuman")) System.out.println(menuList[4].nama + " - Rp " + menuList[4].harga);
        if (menuList[5].kategori.equals("Minuman")) System.out.println(menuList[5].nama + " - Rp " + menuList[5].harga);
        if (menuList[6].kategori.equals("Minuman")) System.out.println(menuList[6].nama + " - Rp " + menuList[6].harga);
        if (menuList[7].kategori.equals("Minuman")) System.out.println(menuList[7].nama + " - Rp " + menuList[7].harga);
    }

    static int cariHarga(String namaMenu) {
        if (menuList[0].nama.equals(namaMenu)) return menuList[0].harga;
        else if (menuList[1].nama.equals(namaMenu)) return menuList[1].harga;
        else if (menuList[2].nama.equals(namaMenu)) return menuList[2].harga;
        else if (menuList[3].nama.equals(namaMenu)) return menuList[3].harga;
        else if (menuList[4].nama.equals(namaMenu)) return menuList[4].harga;
        else if (menuList[5].nama.equals(namaMenu)) return menuList[5].harga;
        else if (menuList[6].nama.equals(namaMenu)) return menuList[6].harga;
        else if (menuList[7].nama.equals(namaMenu)) return menuList[7].harga;
        else return 0;
    }

    static String cariKategori(String namaMenu) {
        if (menuList[0].nama.equals(namaMenu)) return menuList[0].kategori;
        else if (menuList[1].nama.equals(namaMenu)) return menuList[1].kategori;
        else if (menuList[2].nama.equals(namaMenu)) return menuList[2].kategori;
        else if (menuList[3].nama.equals(namaMenu)) return menuList[3].kategori;
        else if (menuList[4].nama.equals(namaMenu)) return menuList[4].kategori;
        else if (menuList[5].nama.equals(namaMenu)) return menuList[5].kategori;
        else if (menuList[6].nama.equals(namaMenu)) return menuList[6].kategori;
        else if (menuList[7].nama.equals(namaMenu)) return menuList[7].kategori;
        else return "";
    }

    static void cetakStruk(String p1, int j1, String p2, int j2, String p3, int j3, String p4, int j4) {

        int total1 = cariHarga(p1) * j1;
        int total2 = cariHarga(p2) * j2;
        int total3 = cariHarga(p3) * j3;
        int total4 = cariHarga(p4) * j4;

        int totalSebelumDiskon = total1 + total2 + total3 + total4;

        // Promo minuman beli 1 gratis 1
        int potonganMinuman = 0;
        if (totalSebelumDiskon > 50000) {
            if (cariKategori(p3).equals("Minuman")) potonganMinuman = cariHarga(p3);
        }

        // Diskon 10% jika > 100.000
        int diskon = 0;
        if (totalSebelumDiskon > 100000) {
            diskon = totalSebelumDiskon / 10;
        }

        int pajak = (totalSebelumDiskon - diskon - potonganMinuman) / 10;
        int service = 20000;

        int totalAkhir = totalSebelumDiskon - diskon - potonganMinuman + pajak + service;

        System.out.println("\n===== STRUK PEMBAYARAN =====");
        System.out.println(p1 + " x" + j1 + " = Rp " + total1);
        System.out.println(p2 + " x" + j2 + " = Rp " + total2);
        System.out.println(p3 + " x" + j3 + " = Rp " + total3);
        System.out.println(p4 + " x" + j4 + " = Rp " + total4);

        System.out.println("\nTotal Sebelum Diskon: Rp " + totalSebelumDiskon);

        if (diskon > 0) System.out.println("Diskon 10%: -Rp " + diskon);
        if (potonganMinuman > 0) System.out.println("Promo Beli 1 Gratis 1 Minuman: -Rp " + potonganMinuman);

        System.out.println("Pajak 10%: Rp " + pajak);
        System.out.println("Biaya Pelayanan: Rp " + service);

        System.out.println("\nTOTAL AKHIR: Rp " + totalAkhir);
    }
}