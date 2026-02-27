package hello.library;

public interface BookRepository {

    void save(Book book); // 책 저장

    Book findById(Long id); // 책 조회
}
