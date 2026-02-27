package hello.library;

public interface BookService {

    void register(Book book); // 책 등록

    Book findBook(Long id); // 책 찾기

    void rentBook(Long id); // 책 대여

    void returnBook(Long id); // 책 반납
}
