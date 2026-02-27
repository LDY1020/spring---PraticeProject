package hello.library;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookServiceImpl implements BookService{

    private final BookRepository bookRepository;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void register(Book book) {
        bookRepository.save(book);
        System.out.println("책 등록 완료 : " + book.getTitle());
    }

    @Override
    public Book findBook(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public void rentBook(Long id) {
        Book book = bookRepository.findById(id);
        if(book != null && !book.isRented()){
            book.setRented(true);
            System.out.println("책 대여 완료 ! = " + book.getTitle());
        }else{
            System.out.println("이미 대여중입니다");
        }
    }

    @Override
    public void returnBook(Long id) {
        Book book = bookRepository.findById(id);
        if(book != null){
            book.setRented(false);
            System.out.println("반납 완료 ! = " + book.getTitle());
        }else{
            System.out.println("반납 불가");
        }
    }
}
