package kz.narxoz.EndtermProject.service.impl;

import kz.narxoz.EndtermProject.dto.FilmDto;
import kz.narxoz.EndtermProject.mapper.FilmMapper;
import kz.narxoz.EndtermProject.model.FilmList;
import kz.narxoz.EndtermProject.rep.FilmRepository;
import kz.narxoz.EndtermProject.service.FilmService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilmServiceImpl implements FilmService {

    private final FilmRepository filmRepository;
    private final FilmMapper filmMapper;

    @Override
    public List<FilmDto> getAll() {
        return filmMapper.toDtoList(filmRepository.findAll());
    }

    @Override
    public FilmDto getById(Long id) {
        return filmRepository.findById(id).map(filmMapper::toDto).orElse(null);
    }

    @Override
    public FilmDto addFilm(FilmDto filmDto) {
        FilmList entity = filmMapper.toEntity(filmDto);
        return filmMapper.toDto(filmRepository.save(entity));
    }

    @Override
    public FilmDto updateFilm(Long id, FilmDto filmDto) {
        FilmList entity = filmRepository.findById(id).orElseThrow();

        entity.setTitle(filmDto.getTitle());
        entity.setGenre(filmDto.getGenre());
        entity.setRating(filmDto.getRating());

        return filmMapper.toDto(filmRepository.save(entity));
    }

    @Override
    public boolean deleteFilm(Long id) {
        if (!filmRepository.existsById(id)) {
            return false;
        }
        filmRepository.deleteById(id);
        return true;
    }
}
