package kz.narxoz.EndtermProject.service;

import kz.narxoz.EndtermProject.dto.FilmDto;

import java.util.List;

public interface FilmService {
    List<FilmDto> getAll();

    FilmDto getById(Long id);

    FilmDto addFilm(FilmDto filmDto);

    FilmDto updateFilm(Long id, FilmDto filmDto);

    boolean deleteFilm(Long id);

}
