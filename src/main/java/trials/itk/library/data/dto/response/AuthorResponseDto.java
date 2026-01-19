package trials.itk.library.data.dto.response;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record AuthorResponseDto(
		UUID id,
		String name,
		List<BookResponseDto> books
) {
}