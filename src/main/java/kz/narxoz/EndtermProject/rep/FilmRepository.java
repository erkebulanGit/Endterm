package kz.narxoz.EndtermProject.rep;

import kz.narxoz.EndtermProject.model.FilmList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmRepository extends JpaRepository<FilmList, Long> {
}
