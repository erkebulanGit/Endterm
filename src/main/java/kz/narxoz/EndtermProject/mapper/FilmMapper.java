package kz.narxoz.EndtermProject.mapper;

import kz.narxoz.EndtermProject.dto.FilmDto;
import kz.narxoz.EndtermProject.model.FilmList;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FilmMapper {
    FilmDto toDto(FilmList filmList);

    FilmList toEntity(FilmDto filmDto);

    List<FilmDto> toDtoList(List<FilmList> entities);
}
