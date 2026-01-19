package trials.itk.library.controller.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import trials.itk.library.controller.AuthorController;
import trials.itk.library.data.dto.request.AuthorRequestDto;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.dto.response.AuthorResponseDto;
import trials.itk.library.service.AuthorService;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class AuthorControllerImpl implements AuthorController {
	
	private final AuthorService authorService;
	
	@Override
	public ResponseEntity<AuthorResponseDto> create(AuthorRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(authorService.create(request));
	}
	
	@Override
	public ResponseEntity<AuthorResponseDto> getById(UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(authorService.getById(id));
	}
	
	@Override
	public ResponseEntity<AuthorResponseDto> update(UUID id, AuthorRequestDto update) {
		return ResponseEntity.status(HttpStatus.OK).body(authorService.update(id, update));
	}
	
	@Override
	public ResponseEntity<Void> delete(UUID id) {
		authorService.delete(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	@Override
	public ResponseEntity<Page<AuthorResponseDto>> getAll(PageRequestDto page) {
		return ResponseEntity.status(HttpStatus.OK).body(authorService.getAll(page));
	}
}