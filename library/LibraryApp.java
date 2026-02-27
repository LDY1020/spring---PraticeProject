package hello.library;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LibraryApp {

    public static void main(String[] args) {
        // 스프링 컨테이너 만들기
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AutoAppConfig.class);

        // BookService 빈 꺼내기
        BookService bookService = context.getBean("bookServiceImpl" , BookService.class);

        // 책 만들기
        Book book1 = new Book(1L, " 해리포터", "조앤 롤링");
        Book book2 = new Book(2L, "반지의 제왕", "톨킨");
        Book book3 = new Book(3L, "어린왕자", "생텍쥐페리");


        // 책 등록
        bookService.register(book1);
        bookService.register(book2);
        bookService.register(book3);

        // 책 대여
        bookService.rentBook(1L);

        // 책 조회
        Book book = bookService.findBook(1L);
        System.out.println("조회한 책 : " + book.getTitle());
        System.out.println("대여중인 책 : " + book.isRented());
    }
}
