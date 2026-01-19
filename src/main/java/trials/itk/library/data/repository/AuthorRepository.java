package trials.itk.library.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import trials.itk.library.data.entity.Author;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface AuthorRepository extends JpaRepository<Author, UUID> {
}
