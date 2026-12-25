/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.LabaKu.backend_labaku.service;

/**
 *
 * @author FARHAN
 */
import com.LabaKu.backend_labaku.model.Pengeluaran;
import com.LabaKu.backend_labaku.model.Kategori;
import com.LabaKu.backend_labaku.repository.PengeluaranRepository;
import com.LabaKu.backend_labaku.repository.KategoriRepository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class PengeluaranService {

    private final PengeluaranRepository pengeluaranRepository;
    private final KategoriRepository kategoriRepository;

    public PengeluaranService(
            PengeluaranRepository pengeluaranRepository,
            KategoriRepository kategoriRepository) {

        this.pengeluaranRepository = pengeluaranRepository;
        this.kategoriRepository = kategoriRepository;
    }

    public List<Pengeluaran> ambilSemua() {
        return pengeluaranRepository.findAll();
    }

    public Pengeluaran ambilBerdasarkanId(Integer id) {
        return pengeluaranRepository.findById(id)
                .orElseThrow(()
                        -> new RuntimeException("Pengeluaran tidak ditemukan"));
    }

    public Pengeluaran simpan(Pengeluaran pengeluaran) {
        return pengeluaranRepository.save(pengeluaran);
    }

    public Pengeluaran ubah(Integer id, Pengeluaran dataBaru) {
        Pengeluaran pengeluaran = ambilBerdasarkanId(id);

        pengeluaran.setTanggal(dataBaru.getTanggal());
        pengeluaran.setDeskripsi(dataBaru.getDeskripsi());
        pengeluaran.setJumlah(dataBaru.getJumlah());
        pengeluaran.setMetodePembayaran(
                dataBaru.getMetodePembayaran());

        if (dataBaru.getKategori() != null) {
            Integer idKategori = dataBaru.getKategori().getId();

            Kategori kategori = kategoriRepository.findById(idKategori)
                    .orElseThrow(()
                            -> new RuntimeException("Kategori tidak ditemukan"));

            pengeluaran.setKategori(kategori);
        } else {
            pengeluaran.setKategori(null);
        }

        return pengeluaranRepository.save(pengeluaran);
    }

    public void hapus(Integer id) {
        Pengeluaran pengeluaran = ambilBerdasarkanId(id);
        pengeluaranRepository.delete(pengeluaran);
    }

    public BigDecimal hitungTotalPengeluaran() {
        return pengeluaranRepository.findAll()
                .stream()
                .map(Pengeluaran::getJumlah)
                .filter(jumlah -> jumlah != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public long hitungJumlahTransaksi() {
        return pengeluaranRepository.count();
    }
}
