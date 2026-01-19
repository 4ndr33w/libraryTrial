package trials.itk.library.service;

import org.springframework.data.domain.Page;
import trials.itk.library.data.dto.request.AuthorRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.AuthorResponseDto;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface AuthorService {
	
	AuthorResponseDto create(AuthorRequestDto requestDto);
	AuthorResponseDto getById(UUID id);
	AuthorResponseDto update(UUID id, AuthorRequestDto update);
	void delete(UUID id);
	Page<AuthorResponseDto> getAll(PageRequestDto page);
}