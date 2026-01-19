package com.example.currency.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.currency.model.Conversion;

public interface ConversionRepository
        extends JpaRepository<Conversion, Long> {
}
