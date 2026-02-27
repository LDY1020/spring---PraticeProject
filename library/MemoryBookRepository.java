package hello.library;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class MemoryBookRepository implements BookRepository {

    private static Map<Long, Book> store = new HashMap<>();

    @Override
    public void save(Book book) {
        store.put(book.getId(), book);
    }

    @Override
    public Book findById(Long id) {
        return store.get(id);
    }
}
