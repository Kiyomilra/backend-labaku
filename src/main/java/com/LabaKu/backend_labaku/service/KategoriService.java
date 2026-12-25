/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.LabaKu.backend_labaku.service;

/**
 *
 * @author FARHAN
 */
import com.LabaKu.backend_labaku.model.Kategori;
import com.LabaKu.backend_labaku.repository.KategoriRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class KategoriService {

    private final KategoriRepository kategoriRepository;

    public KategoriService(KategoriRepository kategoriRepository) {
        this.kategoriRepository = kategoriRepository;
    }

    public List<Kategori> ambilSemua() {
        return kategoriRepository.findAll();
    }

    public Kategori ambilBerdasarkanId(Integer id) {
        return kategoriRepository.findById(id)
                .orElseThrow(()
                        -> new RuntimeException("Kategori tidak ditemukan"));
    }

    public Kategori simpan(Kategori kategori) {
        return kategoriRepository.save(kategori);
    }

    public Kategori ubah(Integer id, Kategori dataBaru) {
        Kategori kategori = ambilBerdasarkanId(id);

        kategori.setNamaKategori(dataBaru.getNamaKategori());
        kategori.setDeskripsi(dataBaru.getDeskripsi());

        return kategoriRepository.save(kategori);
    }

    public void hapus(Integer id) {
        Kategori kategori = ambilBerdasarkanId(id);
        kategoriRepository.delete(kategori);
    }
}
