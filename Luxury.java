/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
class Luxury extends TiketKereta {
    public Luxury(String namaPemesan, int jumlahTiket,
        String lokasiBerangkat, String tujuan, String jadwal) {
        super(namaPemesan, jumlahTiket, lokasiBerangkat, tujuan, jadwal);
        harga = 350000;
    }

    @Override
    public int hitungTotal() {
        return (jumlahTiket * harga) + BIAYA_ADMIN;
    }
}