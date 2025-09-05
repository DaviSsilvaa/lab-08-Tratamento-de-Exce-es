package com.figurinhas.figurinhasfutebol.repository;

import com.figurinhas.figurinhasfutebol.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlbumRepository extends JpaRepository<Album, Long> {
}
