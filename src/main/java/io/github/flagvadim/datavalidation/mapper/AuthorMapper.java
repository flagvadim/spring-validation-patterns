package io.github.flagvadim.datavalidation.mapper;

import io.github.flagvadim.datavalidation.dto.AuthorRequest;
import io.github.flagvadim.datavalidation.dto.AuthorResponse;
import io.github.flagvadim.datavalidation.dto.AuthorSummaryResponse;
import io.github.flagvadim.datavalidation.entity.Author;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface AuthorMapper {

    @Mapping(target = "bookCount", source = "author")
    AuthorResponse toDTO(Author author);

    default Integer mapBookCount(Author author) {
        return author.getBooks() != null ? author.getBooks().size() : 0;
    }

    @Mapping(target = "fullName", source = "author")
    AuthorSummaryResponse toSummaryDTO(Author author);

    default String mapFullName(Author author) {
        return author.getFirstName() + " " + author.getLastName();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    Author toEntity(AuthorRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "books", ignore = true)
    void updateEntityFromRequest(AuthorRequest request, @MappingTarget Author author);
}