package com.sehatkasir.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Transaksi {

    private static int counter = 1;

    private final String id;
    private final LocalDateTime waktu;
    private final List<CartItem> items;
    private final double total;
    private final double bayar;
    private final double kembalian;

    public Transaksi(List<CartItem> items, double total, double bayar, double kembalian) {
        this.id = String.format("TRX-%03d", counter++);
        this.waktu = LocalDateTime.now();
        this.items = Collections.unmodifiableList(new ArrayList<>(items));
        this.total = total;
        this.bayar = bayar;
        this.kembalian = kembalian;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getWaktu() {
        return waktu;
    }

    public String getWaktuFormatted() {
        return waktu.format(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm"));
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public double getBayar() {
        return bayar;
    }

    public double getKembalian() {
        return kembalian;
    }
}
