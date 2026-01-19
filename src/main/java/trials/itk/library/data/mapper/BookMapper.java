package trials.itk.library.data.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import trials.itk.library.data.dto.request.BookRequestDto;
import trials.itk.library.data.dto.response.BookResponseDto;
import trials.itk.library.data.entity.Author;
import trials.itk.library.data.entity.Book;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface BookMapper {
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "author", source = "author")
	Book mapRequestToEntity(BookRequestDto request, Author author);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	Book mapUpdateToEntity(BookRequestDto update, @MappingTarget Book book);
	
	@Mapping(target = "authorId", source = "author.id")
	@Mapping(target = "authorName", source = "author.name")
	BookResponseDto mapToResponse(Book book);
}
