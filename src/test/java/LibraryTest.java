import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import com.darerm1.library.model.Book;
import com.darerm1.library.service.Library;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LibraryTest {
    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();
    }

    @Test
    void testRemove() {
        library.addBook("Название1", "Автор1", 2000);
        library.addBook("Название2", "Автор2", 2001);
        Book removed = library.removeBook(1);
        assertNotNull(removed);
        assertEquals("Название1", removed.getTitle());
        assertNull(library.removeBook(99));
        assertEquals(1, library.listBooks(null).size());
    }

    @Test
    void testFindAndStats() {
        library.addBook("Java для начинающих", "Смит", 2020);
        library.addBook("Программирование на Java", "Джонс", 2019);
        library.addBook("Python в действии", "Смит", 2021);
        List<Book> found = library.findBooks("java");
        assertEquals(2, found.size());
        found = library.findBooks("смит");
        assertEquals(2, found.size());

        String stats = library.getStats();
        assertTrue(stats.contains("Общее количество книг: 3"));
        assertTrue(stats.contains("Самая старая книга: 2019"));
        assertTrue(stats.contains("Самая новая книга: 2021"));
        assertTrue(stats.contains("Смит: 2"));
        assertTrue(stats.contains("Джонс: 1"));
    }

    @Test
    void testListSorting() {
        library.addBook("Кот", "Alpha", 2000);
        library.addBook("Корова", "Beta", 1990);
        library.addBook("Апельсин", "Gamma", 2010);
        List<Book> byTitle = library.listBooks("title");
        assertEquals("Апельсин", byTitle.get(0).getTitle());
        assertEquals("Корова", byTitle.get(1).getTitle());
        assertEquals("Кот", byTitle.get(2).getTitle());

        List<Book> byYear = library.listBooks("year");
        assertEquals(1990, byYear.get(0).getYear());
        assertEquals(2000, byYear.get(1).getYear());
        assertEquals(2010, byYear.get(2).getYear());
    }
}
