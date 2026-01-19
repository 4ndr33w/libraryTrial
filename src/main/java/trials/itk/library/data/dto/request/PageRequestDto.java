package trials.itk.library.data.dto.request;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record PageRequestDto(
		int pageNumber,
		int pageSize,
		String sortDirection,
		String sortField
) {
}
