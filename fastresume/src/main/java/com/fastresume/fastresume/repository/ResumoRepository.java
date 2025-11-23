package com.fastresume.fastresume.repository;

import com.fastresume.fastresume.model.Resumo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumoRepository extends JpaRepository<Resumo, Long> {
}
