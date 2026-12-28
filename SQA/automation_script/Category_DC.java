
package com.knf.dev.librarymanagementsystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.knf.dev.librarymanagementsystem.entity.Book;
import com.knf.dev.librarymanagementsystem.entity.Category;

class Category_DC{

	//creates a new category
	private Category category;
	
	@BeforeEach
	void setUp()
	{
		// Initialize the Category object with the name "Fiction"
		category = new Category("Fiction");
	}

	
	@Test 
	void testCategoryConstructor()
	{
		// coverage for constructor, ensuring proper initialization of Category object.
		Category category = new Category("Fiction");
		assertNotNull(category);
		assertEquals("Fiction", category.getName());
	}

	
	@Test
	void testSetNameWithNull()
	{
		// coverage for setName() with null input, ensuring no name is set.
		category.setName(null);
		assertNull(category.getName());
	}

	@Test
	void testSetNameWithEmptyStrng()
	{
		// coverage for setName() with an empty string, ensuring the name can be empty.
		category.setName("");
		assertEquals("", category.getName());
		
	}
	

	@Test
	void testSetBooksWithNull()
	{
		// coverage for setBooks() with null input, ensuring no books are set.    
		assertNull(category.getBooks());
	}
	

	@Test
	void testSetBooksWithEmptySet()
	{
		// coverage for setBooks() with an empty set, ensuring the books set is empty.
		Set<Book> emptyBooks  = new HashSet<>();
		
		category.setBooks(emptyBooks);
		assertTrue(category.getBooks().isEmpty());
	}

	
	@Test
	void testSetId()
	{
		// coverage for setId() method, ensuring the ID is set correctly.   
		category.setId(1L);
		assertEquals(1L, category.getId());
	}
	
	@Test
	void testCategoryNameSetter()
	{
		// coverage for setName() setter with a valid category name.
		category.setName("Non-Fiction");
		assertEquals("Non-Fiction", category.getName());
	}
	
	
	@Test
	void testGetBooks()
	{
		// coverage for getBooks() method, ensuring the books set is correctly retrieved.
		Set<Book> books = category.getBooks();
		assertNotNull(books);
	}
	
}