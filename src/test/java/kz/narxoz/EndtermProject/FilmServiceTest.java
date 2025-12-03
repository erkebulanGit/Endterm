package kz.narxoz.EndtermProject;

import kz.narxoz.EndtermProject.dto.FilmDto;
import kz.narxoz.EndtermProject.service.FilmService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class FilmServiceTest {

    @Autowired
    private FilmService filmService;

    @Test
    void getAllTest(){

        List<FilmDto> list = filmService.getAll();
        Assertions.assertNotNull(list);

        Assertions.assertEquals(0,list.size());

        for (int i = 0; i < list.size(); i++) {
            FilmDto dtoFilm = list.get(i);
            Assertions.assertNotNull(dtoFilm);

            Assertions.assertNotNull(dtoFilm.getId());
            Assertions.assertNotNull(dtoFilm.getTitle());
            Assertions.assertNotNull(dtoFilm.getGenre());
            Assertions.assertNotNull(dtoFilm.getRating());
        }




    }


    @Test
    void getByIdTest(){
        Random random = new Random();

        int randomIndex = random.nextInt(filmService.getAll().size());
        Long sommeIndex = filmService.getAll().get(randomIndex).getId();

        FilmDto dtoFilm = filmService.getById(sommeIndex);

        Assertions.assertNotNull(dtoFilm);

        Assertions.assertNotNull(dtoFilm.getId());
        Assertions.assertNotNull(dtoFilm.getTitle());
        Assertions.assertNotNull(dtoFilm.getGenre());
        Assertions.assertNotNull(dtoFilm.getRating());

        FilmDto checkFilm = filmService.getById(-1L);

        Assertions.assertNull(checkFilm);



    }


    @Test
    void addFilmTest(){

        FilmDto dtoFilm = new FilmDto();
        dtoFilm.setTitle("filmTest1");
        dtoFilm.setGenre("something");
        dtoFilm.setRating(2);

        FilmDto createdFilm = filmService.addFilm(dtoFilm);
        Assertions.assertNotNull(createdFilm);





    }

    @Test
    void updateFilmTest(){

        Random random = new Random();

        int randomIndex = random.nextInt(filmService.getAll().size());
        Long sommeIndex = filmService.getAll().get(randomIndex).getId();


    }


    @Test
    void deleteFilmTest(){

        Random random = new Random();

        int randomIndex = random.nextInt(filmService.getAll().size());
        Long sommeIndex = filmService.getAll().get(randomIndex).getId();



    }


}
