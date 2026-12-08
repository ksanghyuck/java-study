package access.ex;

public class BookManager {
    private Book[] books = new Book[5];
    private int bookCount;



    public void addBook(Book book) {
        if (bookCount >= books.length) {
            System.out.println("도서목록이 가득 찼습니다.");
            return;
        }
        books[bookCount] = book;
        bookCount++;
    }

    public void displayBooks() {
        System.out.println("도서 목록 출력");

        for (int i = 0; i < bookCount; i++) {
            Book book = books[i];
            System.out.println("책 이름: " + book.getTitle() + ", 가격: " + book.getPrice());
        }
        System.out.println("전체 도서 가격: " + getTotalBook());
    }

    public int getTotalBook() {
        int total = 0;
        for (int i = 0; i < bookCount; i++) {
            Book book = books[i];
            total += book.getPrice();
        }
        return total;
    }
}
