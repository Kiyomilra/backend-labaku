/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.LabaKu.backend_labaku.dto;

/**
 *
 * @author FARHAN
 */
import java.math.BigDecimal;

import java.time.LocalDate;

public record PengeluaranResponse(
        Integer id,
        LocalDate tanggal,
        String deskripsi,
        BigDecimal jumlah,
        Integer kategoriId,
        String namaKategori,
        String metodePembayaran
        ) {

}
