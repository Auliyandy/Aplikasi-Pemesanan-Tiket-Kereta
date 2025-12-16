/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
abstract class TiketKereta {
    protected String namaPemesan;
    protected int jumlahTiket;
    protected int harga;
    protected String lokasiBerangkat;
    protected String tujuan;
    protected String jadwal;  
    protected final int BIAYA_ADMIN = 5000;

    public TiketKereta(String namaPemesan, int jumlahTiket,
        String lokasiBerangkat, String tujuan, String jadwal) {
        this.namaPemesan = namaPemesan;
        this.jumlahTiket = jumlahTiket;
        this.lokasiBerangkat = lokasiBerangkat;
        this.tujuan = tujuan;
        this.jadwal = jadwal;
    }

    public abstract int hitungTotal();
}