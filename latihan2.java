package latihan;

import java.util.Scanner;

public class latihan2 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        float makan, transport, belanja, total;
        float p_makan, p_transport, p_belanja;

        // Input data
        System.out.print("Masukkan pengeluaran Makan: Rp ");
        makan = input.nextFloat();
        
        System.out.print("Masukkan pengeluaran Transport: Rp ");
        transport = input.nextFloat();
        
        System.out.print("Masukkan pengeluaran Belanja: Rp ");
        belanja = input.nextFloat();

        // Proses hitung total
        total = makan + transport + belanja;

        // Proses hitung persentase
        p_makan = (makan / total) * 100;
        p_transport = (transport / total) * 100;
        p_belanja = (belanja / total) * 100;

        // Output informasi
        System.out.println("\n=== PERSENTASE PENGELUARAN ===");
        System.out.println("Total Pengeluaran : Rp " + total);
        System.out.println("Persentase Makan  : " + p_makan + "%");
        System.out.println("Persentase Transport: " + p_transport + "%");
        System.out.println("Persentase Belanja: " + p_belanja + "%");

        input.close();
    }
}