/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.LabaKu.backend_labaku.repository;

/**
 *
 * @author FARHAN
 */
import com.LabaKu.backend_labaku.model.Pengeluaran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PengeluaranRepository
        extends JpaRepository<Pengeluaran, Integer> {

}
