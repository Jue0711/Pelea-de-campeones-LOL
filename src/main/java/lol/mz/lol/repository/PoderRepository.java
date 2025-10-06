package lol.mz.lol.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import lol.mz.lol.api.entity.Poder;

public interface PoderRepository extends JpaRepository<Poder, Long> {
}
