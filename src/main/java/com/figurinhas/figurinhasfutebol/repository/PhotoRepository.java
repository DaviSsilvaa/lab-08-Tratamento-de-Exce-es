package main.java.com.figurinhas.figurinhasfutebol.repository;

import com.figurinhas.figurinhasfutebol.entity.Photo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoRepository extends JpaRepository<Photo, Long> {
}
