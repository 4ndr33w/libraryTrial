package trials.itk.library.service;

import org.springframework.data.domain.Page;
import trials.itk.library.data.dto.request.BookRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.BookResponseDto;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface BookService {
	
	BookResponseDto create(BookRequestDto request);
	BookResponseDto getById(UUID bookId);
	void delete(UUID bookId);
	BookResponseDto update(BookRequestDto update, UUID bookId);
	Page<BookResponseDto> getAll(PageRequestDto page);
	Page<BookResponseDto> getAllByAuthor(UUID authorId, PageRequestDto page);
}