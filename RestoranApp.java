import java.util.Scanner;

class MenuItem {
    String nama;
    int harga;
    String kategori;

    public MenuItem(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class RestoranApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // =============================
        // DATA MENU RESTORAN (ARRAY)
        // =============================
        MenuItem[] menu = {
                new MenuItem("Nasi Padang", 25000, "Makanan"),
                new MenuItem("Ayam Geprek", 20000, "Makanan"),
                new MenuItem("Mie Ayam", 18000, "Makanan"),
                new MenuItem("Sate Ayam", 30000, "Makanan"),

                new MenuItem("Es Teh", 8000, "Minuman"),
                new MenuItem("Jus Alpukat", 15000, "Minuman"),
                new MenuItem("Kopi Hitam", 12000, "Minuman"),
                new MenuItem("Air Mineral", 5000, "Minuman")
        };

        System.out.println("=======================================");
        System.out.println("        MENU RESTORAN SEHAT RASA        ");
        System.out.println("=======================================");
        System.out.printf("%-3s %-15s %-10s %-10s\n", "No", "Nama", "Harga", "Kategori");
        System.out.println("---------------------------------------");

        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%-3d %-15s Rp%-9d %-10s\n",
                    (i + 1), menu[i].nama, menu[i].harga, menu[i].kategori);
        }

        System.out.println("=======================================");

        // =============================
        // INPUT PESANAN (MAX 4 MENU)
        // =============================
        String[] pesananNama = new String[4];
        int[] pesananJumlah = new int[4];
        int jumlahPesanan = 0;

        System.out.println("\nMasukkan pesanan maksimal 4 menu.");
        System.out.println("Format input contoh: Nasi Padang = 2");
        System.out.println("Ketik 'selesai' jika sudah.\n");

        while (jumlahPesanan < 4) {
            System.out.print("Pesanan ke-" + (jumlahPesanan + 1) + " : ");
            String baris = input.nextLine();

            if (baris.equalsIgnoreCase("selesai")) {
                break;
            }

            if (!baris.contains("=")) {
                System.out.println("Format salah! Gunakan format: Nama Menu = Jumlah");
                continue;
            }

            String[] split = baris.split("=");
            String namaMenu = split[0].trim();
            int jumlah;

            try {
                jumlah = Integer.parseInt(split[1].trim());
            } catch (Exception e) {
                System.out.println("Jumlah harus angka!");
                continue;
            }

            // cek apakah menu ada
            boolean ditemukan = false;
            for (MenuItem item : menu) {
                if (item.nama.equalsIgnoreCase(namaMenu)) {
                    ditemukan = true;
                    break;
                }
            }

            if (!ditemukan) {
                System.out.println("Menu tidak ditemukan! Silakan pilih sesuai daftar menu.");
                continue;
            }

            pesananNama[jumlahPesanan] = namaMenu;
            pesananJumlah[jumlahPesanan] = jumlah;
            jumlahPesanan++;
        }

        // =============================
        // HITUNG TOTAL BIAYA PESANAN
        // =============================
        int totalSebelumDiskon = 0;

        int[] hargaItem = new int[jumlahPesanan];
        int[] totalPerItem = new int[jumlahPesanan];
        String[] kategoriItem = new String[jumlahPesanan];

        for (int i = 0; i < jumlahPesanan; i++) {
            for (MenuItem item : menu) {
                if (item.nama.equalsIgnoreCase(pesananNama[i])) {
                    hargaItem[i] = item.harga;
                    kategoriItem[i] = item.kategori;
                    totalPerItem[i] = item.harga * pesananJumlah[i];
                    totalSebelumDiskon += totalPerItem[i];
                    break;
                }
            }
        }

        // =============================
        // PROMO BUY 1 GET 1 MINUMAN
        // jika total > 50.000
        // =============================
        int potonganB1G1 = 0;
        String infoB1G1 = "";

        if (totalSebelumDiskon > 50000) {
            for (int i = 0; i < jumlahPesanan; i++) {
                if (kategoriItem[i].equalsIgnoreCase("Minuman") && pesananJumlah[i] >= 2) {
                    int gratis = pesananJumlah[i] / 2; // beli 2 gratis 1
                    potonganB1G1 = gratis * hargaItem[i];
                    infoB1G1 = "Promo Buy 1 Get 1 (" + pesananNama[i] + ") : -" + potonganB1G1;
                    break; // hanya berlaku untuk 1 menu minuman saja
                }
            }
        }

        int totalSetelahPromo = totalSebelumDiskon - potonganB1G1;

        // =============================
        // DISKON 10% jika total > 100.000
        // =============================
        double diskon = 0;
        if (totalSetelahPromo > 100000) {
            diskon = totalSetelahPromo * 0.10;
        }

        double totalSetelahDiskon = totalSetelahPromo - diskon;

        // =============================
        // PAJAK 10% + SERVICE 20.000
        // =============================
        double pajak = totalSetelahDiskon * 0.10;
        int service = 20000;

        double totalAkhir = totalSetelahDiskon + pajak + service;

        // =============================
        // CETAK STRUK
        // =============================
        System.out.println("\n\n===========================================");
        System.out.println("           STRUK PEMBAYARAN RESTO          ");
        System.out.println("===========================================");
        System.out.printf("%-15s %-7s %-10s %-10s\n", "Menu", "Qty", "Harga", "Total");
        System.out.println("-------------------------------------------");

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.printf("%-15s %-7d Rp%-9d Rp%-9d\n",
                    pesananNama[i], pesananJumlah[i], hargaItem[i], totalPerItem[i]);
        }

        System.out.println("-------------------------------------------");
        System.out.printf("%-25s Rp%-10d\n", "Subtotal", totalSebelumDiskon);

        if (potonganB1G1 > 0) {
            System.out.printf("%-25s Rp-%-9d\n", "Promo Buy 1 Get 1", potonganB1G1);
        }

        if (diskon > 0) {
            System.out.printf("%-25s Rp-%-9.0f\n", "Diskon 10%", diskon);
        }

        System.out.println("-------------------------------------------");
        System.out.printf("%-25s Rp%-10.0f\n", "Total Setelah Diskon", totalSetelahDiskon);

        System.out.printf("%-25s Rp%-10.0f\n", "Pajak 10%", pajak);
        System.out.printf("%-25s Rp%-10d\n", "Biaya Pelayanan", service);

        System.out.println("-------------------------------------------");
        System.out.printf("%-25s Rp%-10.0f\n", "TOTAL BAYAR", totalAkhir);

        System.out.println("===========================================");
        System.out.println(" Terima kasih sudah berkunjung :) ");
        System.out.println("===========================================");

        input.close();
    }
}