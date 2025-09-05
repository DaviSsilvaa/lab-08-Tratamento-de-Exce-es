package com.figurinhas.figurinhasfutebol.repository;

import java.util.List;
import com.figurinhas.figurinhasfutebol.entity.Figurinha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FigurinhaRepository extends JpaRepository<Figurinha, Long> {

    List<Figurinha> findByIdSelecao(Long idSelecao);

    
}
