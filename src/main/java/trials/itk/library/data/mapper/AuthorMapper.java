package trials.itk.library.data.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import trials.itk.library.data.dto.request.AuthorRequestDto;
import trials.itk.library.data.dto.response.AuthorResponseDto;
import trials.itk.library.data.dto.response.BookResponseDto;
import trials.itk.library.data.entity.Author;

import java.util.List;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface AuthorMapper {

	Author mapRequestToEntity(AuthorRequestDto request);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	Author mapUpdateToEntity(AuthorRequestDto update, @MappingTarget Author entity);
	
	@Mapping(target = "books", source = "books")
	AuthorResponseDto mapToResponse(Author entity, List<BookResponseDto> books);
}
