package in.lakshay.service.impl;

import java.util.List;
import java.util.Optional;

import in.lakshay.share.BookNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.lakshay.entity.Book;
import in.lakshay.repo.BookRepository;
import in.lakshay.service.IBookService;

@Service
public class BookServiceImpl implements IBookService{

	@Autowired
	private BookRepository repo;
	
	@Override
	public Long createBook(Book book) {
		book=repo.save(book);
		return book.getId();
	}

	@Override
	public Book findOneBook(Long id) {
		Optional<Book> opt=repo.findById(id);
		if(opt.isPresent())
			return opt.get();
		else
			throw new BookNotFoundException("book '" + id + "' does not exist");
	}

	@Override
	public void deleteOneBook(Long id) {
		repo.delete(findOneBook(id));
		
	}

	@Override
	public void updateBook(Book book) {
		Long id=book.getId();
		if(id!=null && repo.existsById(id)) {
			repo.save(book);
		}else {
			throw new BookNotFoundException("book '" + id + "' does not exist");
		}
		
	}

	@Override
	public List<Book> findBooks() {
		return repo.findAll();
	}

}
