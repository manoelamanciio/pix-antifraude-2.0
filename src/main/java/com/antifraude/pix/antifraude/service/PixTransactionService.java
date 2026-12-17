package com.antifraude.pix.antifraude.service;

import com.antifraude.pix.antifraude.repository.PixTransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class PixTransactionService {

    private final PixTransactionRepository repository;

    public PixTransactionService(PixTransactionRepository repository) {
        this.repository = repository;
    }

}
