package trials.itk.library.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import trials.itk.library.data.dto.request.BookRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.BookResponseDto;
import trials.itk.library.data.entity.Author;
import trials.itk.library.data.entity.Book;
import trials.itk.library.data.enums.EntityType;
import trials.itk.library.data.mapper.BookMapper;
import trials.itk.library.data.repository.AuthorRepository;
import trials.itk.library.data.repository.BookRepository;
import trials.itk.library.exception.AuthorNotFoundException;
import trials.itk.library.exception.BookNotFoundException;
import trials.itk.library.service.BookService;
import trials.itk.library.service.UtilService;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
	
	private final AuthorRepository authorRepository;
	private final BookRepository bookRepository;
	private final BookMapper bookMapper;
	private final UtilService utilService;
	
	@Override
	@Transactional
	public BookResponseDto create(BookRequestDto request) {
		Author existingAuthor = authorRepository.findById(request.authorId()).orElseThrow(
				() -> new AuthorNotFoundException("Author not found"));
		Book book = bookMapper.mapRequestToEntity(request, existingAuthor);
		Book savedBook = bookRepository.save(book);
		
		return bookMapper.mapToResponse(savedBook);
	}
	
	@Override
	@Transactional(readOnly = true)
	public BookResponseDto getById(UUID bookId) {
		Book existingBook = bookRepository.findById(bookId).orElseThrow(
				() -> new BookNotFoundException("Book not found"));
		
		return bookMapper.mapToResponse(existingBook);
	}
	
	@Override
	@Transactional
	public void delete(UUID bookId) {
		Book existingBook = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book not found"));
		bookRepository.delete(existingBook);
	}
	
	@Override
	@Transactional
	public BookResponseDto update(BookRequestDto update, UUID bookId) {
		Book existingBook = bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book not found"));
		Book updatedBook = bookMapper.mapUpdateToEntity(update, existingBook);
		
		return bookMapper.mapToResponse(updatedBook);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<BookResponseDto> getAll(PageRequestDto page) {
		int pageNumber = page.pageNumber() < 1 ? 0 : page.pageNumber() - 1;
		int pageSize = utilService.getPageSize(page);
		Sort.Direction sortDirection = utilService.getSortType(page);
		String sortField = utilService.getSortField(page, EntityType.BOOK);
		
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sortDirection, sortField);
		Page<Book> books = bookRepository.findAll(pageable);
		
		return books.map(bookMapper::mapToResponse);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<BookResponseDto> getAllByAuthor(UUID authorId, PageRequestDto page) {
		Author existingAuthor = authorRepository.findById(authorId).orElseThrow(
				() -> new AuthorNotFoundException("Author not found"));
		
		int pageNumber = page.pageNumber() < 1 ? 0 : page.pageNumber() - 1;
		int pageSize = utilService.getPageSize(page);
		Sort.Direction sortDirection = utilService.getSortType(page);
		String sortField = utilService.getSortField(page, EntityType.BOOK);
		
		Pageable pageable = PageRequest.of(pageNumber, pageSize, sortDirection, sortField);
		Page<Book> books = bookRepository.findAllByAuthorId(pageable, authorId);
		
		return books.map(bookMapper::mapToResponse);
	}
}