package kz.narxoz.EndtermProject.controller;

import kz.narxoz.EndtermProject.dto.FilmDto;
import kz.narxoz.EndtermProject.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/film")
public class FilmApi {

    @Autowired
    private FilmService filmService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(filmService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id){
        return new ResponseEntity<>(filmService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addFilm(@RequestBody FilmDto filmDto){
        filmService.addFilm(filmDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateFilm(@PathVariable(name = "id") Long id,
                                      @RequestBody FilmDto filmDto){
        filmService.updateFilm(id, filmDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFilm(@PathVariable("id") Long id){
        if(filmService.deleteFilm(id)){
            return new ResponseEntity<>(HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
