package com.example.demo.google;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.db.Book;
import com.example.demo.db.BookRepository;

@Service
public class BookService  {
	
	@Autowired
	private BookRepository bookrepository;
	
	public Book save(Book book) {
		return bookrepository.save(book);
	}
	
	public List<Book> getAllBook(){
		return bookrepository.findAll();
	}
	
}
