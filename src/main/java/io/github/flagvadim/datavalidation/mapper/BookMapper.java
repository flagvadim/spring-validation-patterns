package io.github.flagvadim.datavalidation.mapper;

import io.github.flagvadim.datavalidation.dto.BookRequest;
import io.github.flagvadim.datavalidation.dto.BookResponse;
import io.github.flagvadim.datavalidation.entity.Book;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {AuthorMapper.class},
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface BookMapper {

    @Mapping(source = "author", target = "author")
    BookResponse toDTO(Book book);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    Book toEntity(BookRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    void updateEntityFromRequest(BookRequest request, @MappingTarget Book book);

    List<BookResponse> toDTOList(List<Book> books);
}