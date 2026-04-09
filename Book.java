public class Book {
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public void borrow() {
        if (!isBorrowed){
            isBorrowed = true;
        }
        else {
            System.out.print("This book is already borrowed.");
        }
        
    }

    public void returnBook() {
        if (isBorrowed) {
            isBorrowed = false;
        } 
        else {
            System.out.println("This book wasn't borrowed.");
        }
    }

    public String toString() {
        return title + " by " + author + (isBorrowed ? " (Borrowed)" : "");
    }
}