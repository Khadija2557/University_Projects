
package com.knf.dev.librarymanagementsystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.knf.dev.librarymanagementsystem.entity.Book;
import com.knf.dev.librarymanagementsystem.entity.Publisher;

class Publisher_SC{

	// Publisher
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
		//test the publisher name 
		Publisher publisher = new Publisher("New Publisher");
		assertNotNull(publisher);
		assertEquals("New Publisher", publisher.getName());
	}

	
	@Test
	void testGetId()
	{
		//test the publisher id
		publisher.setId(1L);
		assertEquals(1L, publisher.getId());
	}
	
	
	@Test
	void testSetId()
	{
		//test the publisher id setter function	
		publisher.setId(2L);
		assertEquals(2L, publisher.getId());
	}
	

	
	@Test
	void testGetName()
	{
		assertEquals("Test Publisher", publisher.getName());
	}
	

	
	@Test
	void testSetName()
	{
		publisher.setName("Updated Publisher");
		assertEquals("Updated Publisher", publisher.getName());
	}

	
	@Test
	void testGetBooks()
	{
		assertNotNull(publisher.getBooks());
	}
	

	@Test
	void testSetBooks()
	{
		Set<Book> books = new HashSet<>();
		
		publisher.setBooks(books);
		assertEquals(books, publisher.getBooks());
	}
	
	

}
