/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.LabaKu.backend_labaku.controller;

/**
 *
 * @author FARHAN
 */
import com.LabaKu.backend_labaku.dto.KategoriRequest;
import com.LabaKu.backend_labaku.dto.KategoriResponse;
import com.LabaKu.backend_labaku.model.Kategori;
import com.LabaKu.backend_labaku.service.KategoriService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kategori")
public class KategoriController {

    private final KategoriService kategoriService;

    public KategoriController(KategoriService kategoriService) {
        this.kategoriService = kategoriService;
    }

    @GetMapping
    public List<KategoriResponse> ambilSemua() {
        return kategoriService.ambilSemua()
                .stream()
                .map(k -> new KategoriResponse(
                k.getId(),
                k.getNamaKategori(),
                k.getDeskripsi()))
                .toList();
    }

    @PostMapping
    public KategoriResponse simpan(
            @RequestBody KategoriRequest request) {

        Kategori kategori = new Kategori(
                request.namaKategori(),
                request.deskripsi());

        Kategori hasil = kategoriService.simpan(kategori);

        return new KategoriResponse(
                hasil.getId(),
                hasil.getNamaKategori(),
                hasil.getDeskripsi());
    }

    @PutMapping("/{id}")
    public KategoriResponse ubah(
            @PathVariable Integer id,
            @RequestBody KategoriRequest request) {

        Kategori data = new Kategori(
                request.namaKategori(),
                request.deskripsi());

        Kategori hasil = kategoriService.ubah(id, data);

        return new KategoriResponse(
                hasil.getId(),
                hasil.getNamaKategori(),
                hasil.getDeskripsi());
    }

    @DeleteMapping("/{id}")
    public void hapus(@PathVariable Integer id) {
        kategoriService.hapus(id);
    }
}
