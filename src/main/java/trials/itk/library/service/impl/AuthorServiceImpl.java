package trials.itk.library.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import trials.itk.library.data.dto.request.AuthorRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.AuthorResponseDto;
import trials.itk.library.data.dto.response.BookResponseDto;
import trials.itk.library.data.entity.Author;
import trials.itk.library.data.enums.EntityType;
import trials.itk.library.data.mapper.AuthorMapper;
import trials.itk.library.data.mapper.BookMapper;
import trials.itk.library.data.repository.AuthorRepository;
import trials.itk.library.exception.AuthorNotFoundException;
import trials.itk.library.service.AuthorService;
import trials.itk.library.service.UtilService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

	private final AuthorRepository authorRepository;
	private final AuthorMapper authorMapper;
	private final UtilService utilService;
	private final BookMapper bookMapper;
	
	@Override
	@Transactional
	public AuthorResponseDto create(AuthorRequestDto requestDto) {
		Author author = authorMapper.mapRequestToEntity(requestDto);
		Author savedAuthor = authorRepository.save(author);
		
		return authorMapper.mapToResponse(savedAuthor, null);
	}
	
	@Override
	@Transactional(readOnly = true)
	public AuthorResponseDto getById(UUID id) {
		Author author = authorRepository.findById(id).orElseThrow(
				() -> new AuthorNotFoundException("Author not found"));
		
		List<BookResponseDto> books = author.getBooks().stream().map(bookMapper::mapToResponse).toList();
		
		return authorMapper.mapToResponse(author, books);
	}
	
	@Override
	@Transactional
	public AuthorResponseDto update(UUID id, AuthorRequestDto update) {
		Author existingAuthor = authorRepository.findById(id).orElseThrow(
				() -> new AuthorNotFoundException("Author not found"));
		
		Author updatedAuthor = authorMapper.mapUpdateToEntity(update, existingAuthor);
		List<BookResponseDto> books = updatedAuthor.getBooks().stream().map(bookMapper::mapToResponse).toList();
		
		return authorMapper.mapToResponse(updatedAuthor, books);
	}
	
	@Override
	@Transactional
	public void delete(UUID id) {
		Author existingAuthor = authorRepository.findById(id).orElseThrow(
				() -> new AuthorNotFoundException("Author not found"));
		authorRepository.delete(existingAuthor);
	}
	
	@Override
	public Page<AuthorResponseDto> getAll(PageRequestDto page) {
		int pageNumber = page.pageNumber() < 1 ? 0 : page.pageNumber() - 1;
		int pageSize = utilService.getPageSize(page);
		Sort.Direction sortDirection = utilService.getSortType(page);
		String sortField = utilService.getSortField(page, EntityType.AUTHOR);
		
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sortDirection, sortField);
		Page<Author> authors = authorRepository.findAll(pageable);
		Page<AuthorResponseDto> authorsResponse = authors.map(x -> {
			List<BookResponseDto> books = x.getBooks().stream().map(bookMapper::mapToResponse).toList();
			return authorMapper.mapToResponse(x, books);
		});

		return authorsResponse;
	}
}