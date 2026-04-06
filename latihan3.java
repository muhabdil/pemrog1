package latihan;

import java.util.Scanner;

public class latihan3 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        double makan, transport, belanja;
        double total_sebelum_diskon, diskon, total_setelah_diskon;

        // Input data pengeluaran
        System.out.print("Masukkan pengeluaran Makan: Rp ");
        makan = input.nextDouble();
        
        System.out.print("Masukkan pengeluaran Transport: Rp ");
        transport = input.nextDouble();
        
        System.out.print("Masukkan pengeluaran Belanja: Rp ");
        belanja = input.nextDouble();

        // 1. Hitung total pengeluaran sebelum diskon
        total_sebelum_diskon = makan + transport + belanja;

        // 2. Hitung besar diskon yang didapatkan (10%)
        diskon = total_sebelum_diskon * 10 / 100;

        // 3. Hitung total pembayaran setelah diskon
        total_setelah_diskon = total_sebelum_diskon - diskon;

        // Output informasi
        System.out.println("\n=== RINCIAN PENGELUARAN & DISKON ===");
        System.out.println("Total sebelum diskon : Rp " + total_sebelum_diskon);
        System.out.println("Besar diskon (10%)   : Rp " + diskon);
        System.out.println("------------------------------------");
        System.out.println("Total bayar (setelah diskon): Rp " + total_setelah_diskon);

        input.close();
    }
}