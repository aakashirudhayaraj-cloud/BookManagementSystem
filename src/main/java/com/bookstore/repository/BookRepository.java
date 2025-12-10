package com.bookstore.repository;

import com.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    // Custom query methods
    List<Book> findByAuthor(String author);
    
    List<Book> findByGenre(String genre);
    
    List<Book> findByPublicationYear(Integer year);
    
    Book findByIsbn(String isbn);
    
    List<Book> findByTitleContainingIgnoreCase(String title);
    
    List<Book> findByAuthorContainingIgnoreCase(String authorName);
    
    List<Book> findByPriceBetween(Double minPrice, Double maxPrice);
}