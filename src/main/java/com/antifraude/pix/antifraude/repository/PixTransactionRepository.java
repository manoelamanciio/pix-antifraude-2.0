package com.antifraude.pix.antifraude.repository;

import com.antifraude.pix.antifraude.model.PixTransaction;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PixTransactionRepository extends JpaRepository <PixTransaction,Long> {

}
