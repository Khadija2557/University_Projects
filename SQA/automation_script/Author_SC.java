
package com.knf.dev.librarymanagementsystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.knf.dev.librarymanagementsystem.entity.Author;
import com.knf.dev.librarymanagementsystem.entity.Book;

class Author_SC{
	
	//Declare Author object to be used in multiple tests
	private Author author;
	
	//Set up the initial conditions before each test
	@BeforeEach
	void setUp() {
		
		//Initialize the Author object with name and description
		author = new Author("John Doe", "An established author");
	}
	
	//Test method to check the getter for the author's ID
	@Test
	void testGetId() {
		author.setId(1L);
		assertEquals(1L, author.getId()); //assert id is correctly retrieved
	}

	//Test to check the setter for the author's ID
	@Test
	void testSetId()
	{
		author.setId(2L);
		assertEquals(1L, author.getId()); //assert the Id has been updated correctly
	}
	

	//Test to check the getter for author's name
	@Test
	void testGetName()
	{
		assertEquals("John Doe", author.getName()); //assert author's name matches the expected value
	}
	
	
	//Test to check the setter for author's name
	@Test
	void testSetName()
	{
		author.setName("Jane Doe");  //change author's name
		assertEquals("Jane Doe", author.getName());  //assert the name is updated
	}

	
	//Test to check the getter for author's description
	@Test
	void testGetDescription()
	{
		assertEquals("An established author", author.getDescription());  //assert the description matches the expected value
	}
	
	
	//Test to check setter for author's description
	@Test
	void testSetDescription()
	{
		author.setDescription("A beginner author");  //change author's description
		assertEquals("A beginner author", author.getDescription()); //assert description is updated
	}
	
	
	//Test to check the getter for authors books
	@Test
	void testGetBooks()
	{
		Set<Book> books = new HashSet<>();  //create a set to hold books
		Book book = new Book();   //create a new book object
		books.add(book);   //add the book to the set
		author.setBooks(books);   //set the author's books to this set
		
		assertEquals(books, author.getBooks());   //assert that the books set is correctly retrieved
	}

	
	//Test to check the setter for author's books
	@Test
	void testSetBooks()
	{
		Set<Book> books = new HashSet<>();  //create set to hold books
		Book book1 = new Book();   //create a new book object
		Book book2 = new Book();    //create another book object
		books.add(book1);   //add the first book to the set
		books.add(book2);   //add the second book to the set
		
		author.setBooks(books);   //set the author's books to this set
		assertEquals(2, author.getBooks().size());  //assert no. of books is correct
		assertTrue(author.getBooks().contains(book1)); //assert first book is contained in set
		assertTrue(author.getBooks().contains(book2)); //assert second book is contained in set
	}
	

	//Test to check the default constructor
	@Test
	void testDefaultConstructor()
	{
		Author author_default = new Author();   //Create a default author obj
		
		assertNotNull(author_default);         //assert obj is not null
		assertNull(author_default.getId());    //assert id is null by default
		assertNull(author_default.getName());    //assert name is null by default
		assertNull(author_default.getDescription());   //assert description is null by default
		assertNull(author_default.getBooks());          //assert books set is not null
		assertTrue(author_default.getBooks().isEmpty());  //assert books set is empty by default
	}
	

	@Test
	void testParametrizedConstructor()
	{
		//checking values  passed during initialization 
		assertEquals("John Doe", author.getName());
		assertEquals("An established author", author.getDescription());
		assertNotNull(author.getBooks());     //assert book set is ot null
		assertTrue(author.getBooks().isEmpty());  //assert books set is empty initially
		
	}

}