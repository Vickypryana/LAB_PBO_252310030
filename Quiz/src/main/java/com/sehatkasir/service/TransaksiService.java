package com.sehatkasir.service;

import java.util.ArrayList;
import java.util.List;

import com.sehatkasir.model.Transaksi;

public final class TransaksiService {

    private static final List<Transaksi> RIWAYAT = new ArrayList<>();

    private TransaksiService() {
    }

    public static void catat(Transaksi t) {
        RIWAYAT.add(t);
    }

    public static List<Transaksi> getAll() {
        return new ArrayList<>(RIWAYAT);
    }

    public static int jumlah() {
        return RIWAYAT.size();
    }

    public static double totalPendapatan() {
        double total = 0;
        for (Transaksi t : RIWAYAT) {
            total += t.getTotal();
        }
        return total;
    }
}
