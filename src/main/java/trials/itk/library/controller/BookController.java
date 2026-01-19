package trials.itk.library.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import trials.itk.library.data.dto.request.BookRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.BookResponseDto;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/books")
public interface BookController {
	
	@PostMapping
	ResponseEntity<BookResponseDto> create(@RequestBody BookRequestDto request);
	@PatchMapping("/{bookId}")
	ResponseEntity<BookResponseDto> update(@RequestBody BookRequestDto update, @PathVariable UUID bookId);
	@DeleteMapping("/{bookId}")
	ResponseEntity<Void> delete(@PathVariable UUID bookId);
	@GetMapping("/{bookId}")
	ResponseEntity<BookResponseDto> getById(@PathVariable UUID bookId);
	@PostMapping("/page")
	ResponseEntity<Page<BookResponseDto>> getAll(@RequestBody PageRequestDto page);
	@PostMapping("/author/{authorId}")
	ResponseEntity<Page<BookResponseDto>> getAllByAuthor(@PathVariable UUID authorId, @RequestBody PageRequestDto page);
}