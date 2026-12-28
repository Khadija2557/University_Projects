
package com.knf.dev.librarymanagementsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.HashSet;
import java.util.Set;

import com.knf.dev.librarymanagementsystem.entity.Book;
import com.knf.dev.librarymanagementsystem.entity.Publisher;

class Publisher_DC{
	
	// Construct the publisher
	private Publisher publisher;
	
	@BeforeEach
	void setUp()
	{
		// Initialize the publisher with the name "Test Publisher"
		publisher = new Publisher("Test Publisher");
	}
	
	
	@Test
	void testConstructor()
	{
		//test the publishers name
		Publisher publisher = new Publisher("New Publisher");
		assertNotNull(publisher);
		assertEquals("New Publisher", publisher.getName());
	}
	

	@Test
	void testGetId()
	{
		//test the publisher's id
		publisher.setId(1L);
		assertEquals(1L, publisher.getId());
	}
	

	@Test
	void testSetId()
	{
	    //test the publisher's id
		publisher.setId(2L);
		assertEquals(2L, publisher.getId());
	}
	
	
	@Test 
	void testGetName()
	{
		//test the publisher's name
		assertEquals("Test Publisher", publisher.getName());
	}

	@Test 
	void testSetName()
	{
		//test updating the publisher's name
		publisher.setName("Updated Publisher");
		assertEquals("Updated Publisher", publisher.getName());
	}
	
	
	@Test
	void testGetBooks()
	{
		//test the publisher's books set
		assertNotNull(publisher.getBooks());
	}

	@Test
	void testSetBooks()
	{
		//test setting the publisher's books set
		Set<Book> books = new HashSet<>();
		
		publisher.setBooks(books);
		assertEquals(books, publisher.getBooks());
	}
	
	
	@Test
	void testNullName()
	{
		publisher.setName(null);
		assertNull(publisher.getName());
	}
	

	@Test
	void testBooksNotNull()
	{
		Set<Book> books = new HashSet<>();
		
		publisher.setBooks(books);
		assertNotNull(publisher.getBooks());
	}
}