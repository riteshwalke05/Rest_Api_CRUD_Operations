package in.ashokit.repo;

import java.awt.print.Book;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import in.ashokit.entity.Books;

@RepositoryRestResource(path="books")
public interface BooksRepository extends JpaRepository<Books, Integer>{
	public List<Book>findBybNameContaining(@Param  ("name") String name);

}
