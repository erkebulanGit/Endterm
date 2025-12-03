package kz.narxoz.EndtermProject;

import kz.narxoz.EndtermProject.dto.FilmDto;
import kz.narxoz.EndtermProject.mapper.FilmMapper;
import kz.narxoz.EndtermProject.model.FilmList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class FilmMapperTest {

    @Autowired
    private FilmMapper filmMapper;


    @Test
    void convertToDtoTest() {

        FilmList entityFilm = new FilmList(1L, "film1", "comedy", 7);
        FilmDto dtoFilm = filmMapper.toDto(entityFilm);

        Assertions.assertNotNull(dtoFilm);

        Assertions.assertNotNull(dtoFilm.getId());
        Assertions.assertNotNull(dtoFilm.getTitle());
        Assertions.assertNotNull(dtoFilm.getGenre());
        Assertions.assertNotNull(dtoFilm.getRating());

        Assertions.assertEquals(entityFilm.getId(), dtoFilm.getId());
        Assertions.assertEquals(entityFilm.getTitle(), dtoFilm.getTitle());
        Assertions.assertEquals(entityFilm.getGenre(), dtoFilm.getGenre());
        Assertions.assertEquals(entityFilm.getRating(), dtoFilm.getRating());

    }

    @Test
    void convertToEntityTest() {

        FilmDto dtoFilm = new FilmDto(1L, "film1", "comedy", 7);
        FilmList entityFilm = filmMapper.toEntity(dtoFilm);

        Assertions.assertNotNull(entityFilm);

        Assertions.assertNotNull(entityFilm.getId());
        Assertions.assertNotNull(entityFilm.getTitle());
        Assertions.assertNotNull(entityFilm.getGenre());
        Assertions.assertNotNull(entityFilm.getRating());

        Assertions.assertEquals(dtoFilm.getId(), entityFilm.getId());
        Assertions.assertEquals(dtoFilm.getTitle(), entityFilm.getTitle());
        Assertions.assertEquals(dtoFilm.getGenre(), entityFilm.getGenre());
        Assertions.assertEquals(dtoFilm.getRating(), entityFilm.getRating());


    }

    @Test
    void convertToDtoListTest() {

        List<FilmList> entityList = new ArrayList<>();
        entityList.add(new FilmList(1L, "film1", "comedy", 7));
        entityList.add(new FilmList(2L, "film2", "drama", 8));
        entityList.add(new FilmList(3L, "film3", "fantastic", 9));

        List<FilmDto> dtoList = filmMapper.toDtoList(entityList);
        Assertions.assertNotNull(dtoList);

        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            FilmList list = entityList.get(i);
            Assertions.assertNotNull(list);

            Assertions.assertNotNull(list.getId());
            Assertions.assertNotNull(list.getTitle());
            Assertions.assertNotNull(list.getGenre());
            Assertions.assertNotNull(list.getRating());

        }

    }

}
