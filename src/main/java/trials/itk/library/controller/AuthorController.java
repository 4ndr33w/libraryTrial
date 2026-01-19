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
import trials.itk.library.data.dto.request.AuthorRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.AuthorResponseDto;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/authors")
public interface AuthorController {
	
	@PostMapping
	ResponseEntity<AuthorResponseDto> create(@RequestBody AuthorRequestDto request);
	@GetMapping("/{id}")
	ResponseEntity<AuthorResponseDto> getById(@PathVariable UUID id);
	@PatchMapping("/{id}")
	ResponseEntity<AuthorResponseDto> update(@PathVariable UUID id, @RequestBody AuthorRequestDto update);
	@DeleteMapping("/{id}")
	ResponseEntity<Void> delete(@PathVariable UUID id);
	@PostMapping("/page")
	ResponseEntity<Page<AuthorResponseDto>> getAll(@RequestBody PageRequestDto page);
}