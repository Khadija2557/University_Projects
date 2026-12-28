
package com.knf.dev.librarymanagementsystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.knf.dev.librarymanagementsystem.entity.Book;
import com.knf.dev.librarymanagementsystem.entity.Category;

class Category_SC{
	
private Category category;
	
	@BeforeEach
	void setUp()
	{
		// Initialize the category with the name "Fiction"
		category = new Category("Fiction");
	}
	
	
	@Test
	void testCategoryConstructor()
	{
		// Statement coverage for the constructor
		Category category = new Category("Fiction");
		assertNotNull(category);
		assertEquals("Fiction", category.getName());
	}

	
	@Test
	
	void testSetName()
	{
		// Statement coverage for the setName() method
		category.setName("Non-Fiction");
		assertEquals("Non-Fiction", category.getName());
	}
	

	@Test
	void testSetBooks()
	{
		// Statement coverage for the setBooks() method
		Set<Book> books = new HashSet<>();
		category.setBooks(books);
		assertEquals(books, category.getBooks());
	}
	
	
	@Test
	void testGetBooks()
	{
		// Statement coverage for the getBooks() method
		Set<Book> books = category.getBooks();
		assertNotNull(books);
	}

	
	@Test
	void testGetId()
	{
		// Statement coverage for the getId() method
		Long id = category.getId();
		assertNull(id);
	}

	
	@Test
	void testSetId()
	{
		// Statement coverage for the setId() method
		category.setId(1L);
		assertEquals(1L, category.getId());
	}
}