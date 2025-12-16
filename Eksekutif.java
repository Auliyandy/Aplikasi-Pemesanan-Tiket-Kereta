/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
class Eksekutif extends TiketKereta {
    public Eksekutif(String namaPemesan, int jumlahTiket,
        String lokasiBerangkat, String tujuan, String jadwal) {
        super(namaPemesan, jumlahTiket, lokasiBerangkat, tujuan, jadwal);
        harga = 200000;
    }

    @Override
    public int hitungTotal() {
        return (jumlahTiket * harga) + BIAYA_ADMIN;
    }
}