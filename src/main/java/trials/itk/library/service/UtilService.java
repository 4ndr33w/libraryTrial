package trials.itk.library.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import trials.itk.library.data.dto.request.PageRequestDto;
import trials.itk.library.data.enums.EntityType;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
public class UtilService {
	
	public int getPageSize(PageRequestDto page) {
		if(page.pageSize() < 1) {
			return 10;
		}
		if(page.pageSize() > 25) {
			return 25;
		}
		else {
			return page.pageSize();
		}
	}
	
	public Sort.Direction getSortType(PageRequestDto page) {
		if(page.sortDirection().equals(Sort.Direction.DESC.name())) {
			return Sort.Direction.DESC;
		}
		else {
			try {
				return Sort.Direction.fromString(page.sortDirection());
			}
			catch(Exception e) {
				return Sort.Direction.ASC;
			}
		}
	}
	
	public String getSortField(PageRequestDto page, EntityType type) {
		if (page.sortField() == null || page.sortField().equals("string")) {
			if (type.equals(EntityType.AUTHOR)) {
				return "name";
			}
			return "title";
		}
		return page.sortField();
	}
}