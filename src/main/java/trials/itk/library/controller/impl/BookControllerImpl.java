package trials.itk.library.controller.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import trials.itk.library.controller.BookController;
import trials.itk.library.data.dto.request.BookRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.BookResponseDto;
import trials.itk.library.service.BookService;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class BookControllerImpl implements BookController {
	
	private final BookService bookService;
	
	@Override
	public ResponseEntity<BookResponseDto> create(BookRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(bookService.create(request));
	}
	
	@Override
	public ResponseEntity<BookResponseDto> update(BookRequestDto update, UUID bookId) {
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(bookService.update(update, bookId));
	}
	
	@Override
	public ResponseEntity<Void> delete(UUID bookId) {
		bookService.delete(bookId);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	@Override
	public ResponseEntity<BookResponseDto> getById(UUID bookId) {
		return ResponseEntity.status(HttpStatus.OK).body(bookService.getById(bookId));
	}
	
	@Override
	public ResponseEntity<Page<BookResponseDto>> getAll(PageRequestDto page) {
		return ResponseEntity.status(HttpStatus.OK).body(bookService.getAll(page));
	}
	
	@Override
	public ResponseEntity<Page<BookResponseDto>> getAllByAuthor(UUID authorId, PageRequestDto page) {
		return ResponseEntity.status(HttpStatus.OK).body(bookService.getAllByAuthor(authorId, page));
	}
}