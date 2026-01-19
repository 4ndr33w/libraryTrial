package trials.itk.library.data.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import trials.itk.library.data.entity.Book;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface BookRepository extends JpaRepository<Book, UUID> {
	
	@Query("SELECT b FROM Book b WHERE b.author.id = :authorId")
	Page<Book> findAllByAuthorId(Pageable pageable, @Param("authorId") UUID authorId);
}
