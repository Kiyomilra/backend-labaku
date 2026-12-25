package com.LabaKu.backend_labaku.controller;

import com.LabaKu.backend_labaku.dto.PengeluaranRequest;
import com.LabaKu.backend_labaku.dto.PengeluaranResponse;
import com.LabaKu.backend_labaku.model.Pengeluaran;
import com.LabaKu.backend_labaku.model.Kategori;
import com.LabaKu.backend_labaku.repository.KategoriRepository;
import com.LabaKu.backend_labaku.service.PengeluaranService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pengeluaran")
public class PengeluaranController {

    private final PengeluaranService pengeluaranService;
    private final KategoriRepository kategoriRepository;

    public PengeluaranController(
            PengeluaranService pengeluaranService,
            KategoriRepository kategoriRepository) {

        this.pengeluaranService = pengeluaranService;
        this.kategoriRepository = kategoriRepository;
    }

    private PengeluaranResponse ubahResponse(Pengeluaran p) {
        return new PengeluaranResponse(
                p.getId(),
                p.getTanggal(),
                p.getDeskripsi(),
                p.getJumlah(),
                p.getKategori() != null
                ? p.getKategori().getId() : null,
                p.getKategori() != null
                ? p.getKategori().getNamaKategori() : null,
                p.getMetodePembayaran());
    }

    private Pengeluaran buatData(PengeluaranRequest request) {
        Pengeluaran p = new Pengeluaran();

        p.setTanggal(request.tanggal());
        p.setDeskripsi(request.deskripsi());
        p.setJumlah(request.jumlah());
        p.setMetodePembayaran(request.metodePembayaran());

        if (request.kategoriId() != null) {
            Kategori kategori = kategoriRepository
                    .findById(request.kategoriId())
                    .orElseThrow(()
                            -> new RuntimeException("Kategori tidak ditemukan"));

            p.setKategori(kategori);
        }

        return p;
    }

    @GetMapping
    public List<PengeluaranResponse> ambilSemua() {
        return pengeluaranService.ambilSemua()
                .stream()
                .map(this::ubahResponse)
                .toList();
    }

    @PostMapping
    public PengeluaranResponse simpan(
            @RequestBody PengeluaranRequest request) {

        return ubahResponse(
                pengeluaranService.simpan(buatData(request)));
    }

    @PutMapping("/{id}")
    public PengeluaranResponse ubah(
            @PathVariable Integer id,
            @RequestBody PengeluaranRequest request) {

        return ubahResponse(
                pengeluaranService.ubah(id, buatData(request)));
    }

    @DeleteMapping("/{id}")
    public void hapus(@PathVariable Integer id) {
        pengeluaranService.hapus(id);
    }

    @GetMapping("/ringkasan")
    public Object ringkasan() {
        return new Object() {
            public final java.math.BigDecimal total
                    = pengeluaranService.hitungTotalPengeluaran();

            public final long jumlah
                    = pengeluaranService.hitungJumlahTransaksi();
        };
    }
}
