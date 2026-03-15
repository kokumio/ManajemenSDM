package com.juaracoding.learnjava;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HRManagementTest {
    private Divisi itDivisi;

    @BeforeMethod
    public void setUp() {
        // Inisialisasi objek baru setiap kali test dijalankan agar data bersih
        itDivisi = new Divisi("IT");
    }

    @DataProvider(name = "dataGaji")
    public Object[][] dataGaji() {
        return new Object[][] {
            {"Budi", "Manager", 10000000.0, 15000000.0}, // 10jt + 5jt
            {"Ani", "Staff", 5000000.0, 7000000.0},      // 5jt + 2jt
            {"Candra", "Magang", 3000000.0, 3000000.0}   // Lainnya: +0
        };
    }

    @Test(dataProvider = "dataGaji")
    public void testHitungGajiTotal(String nama, String jabatan, double gajiPokok, double ekspektasi) {
        Karyawan k = new Karyawan(nama, jabatan, gajiPokok);
        Assert.assertEquals(k.hitungGajiTotal(), ekspektasi, "Gaji untuk " + jabatan + " salah!");
    }

    @Test
    public void testUpdateGajiPersentase() {
        Karyawan k = new Karyawan("Dedi", "Staff", 5000000);
        k.updateGaji(10); // Naik 10%
        Assert.assertEquals(k.getGajiPokok(), 5500000.0, 0.01); 
    }

    @Test
    public void testValidasiJumlahKaryawan() {
        itDivisi.tambahKaryawan(new Karyawan("Eka", "Staff", 4000000));
        itDivisi.tambahKaryawan(new Karyawan("Feri", "Manager", 9000000));
        
        Assert.assertEquals(itDivisi.getJumlahKaryawan(), 2, "Jumlah karyawan tidak cocok!");
    }
}