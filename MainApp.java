/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class MainApp {
    public static void main(String[] args) {
        TiketKereta tiket = new Ekonomi("Alya", 2, "Jakarta", "Bandung", "06:00 - 09:00");

        System.out.println("Nama Pemesan : " + tiket.namaPemesan);
        System.out.println("Rute : " + tiket.lokasiBerangkat + " - " + tiket.tujuan);
        System.out.println("Jadwal : " + tiket.jadwal);
        System.out.println("Total Bayar : " + tiket.hitungTotal());
        }
}
