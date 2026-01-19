package trials.itk.library.data.dto.request;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record BookRequestDto(
		String title,
		UUID authorId
) {
}
