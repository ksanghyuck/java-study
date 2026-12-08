package access.ex;

public class BookManagerMain {
    public static void main(String[] args) {
        BookManager manager = new BookManager();

        Book book1 = new Book("자바 입문", 15000);
        Book book2 = new Book("객체지향", 20000);
        Book book3 = new Book("알고리즘", 18000);

        manager.addBook(book1);
        manager.addBook(book2);
        manager.addBook(book3);

        manager.displayBooks();
    }
}
