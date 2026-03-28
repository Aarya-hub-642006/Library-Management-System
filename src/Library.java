public interface Library {
    void addBook(String name);
    void showBooks();
    void issueBook(String name);
    void returnBook(String name, int daysLate);
}