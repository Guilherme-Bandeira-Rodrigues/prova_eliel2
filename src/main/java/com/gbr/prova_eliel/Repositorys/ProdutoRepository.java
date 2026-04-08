package com.gbr.prova_eliel.Repositorys;

import com.gbr.prova_eliel.Entitys.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {
}
