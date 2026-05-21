import java.util.*;

// Records — immutable data
record Book(String isbn, String title, String author, String genre, int year) {
    }
record BorrowRecord(String memberId, String isbn, java.time.LocalDate borrowDate) {}
 
// Enum
enum MembershipType { BASIC, PREMIUM }
 
// Interfaces
interface BookRepository   { 
    void add(Book b); 
    Book findByIsbn(String isbn); 
    Book[] search(String query); 
    Book[] getAll(); 
    boolean remove(String isbn); }
interface MemberRepository { 
    void register(Member m); 
    Member findById(String id); 
    Member[] getAll(); }
 
// Classes
class Member {  
    private final String id;
    private final String name;
    private final MembershipType membershipType;
    private BorrowRecord[] history=new BorrowRecord[100];
    int historyCount=0;
    public Member(String id,String name,MembershipType membershipType){
        this.id=id;
        this.name=name;
        this.membershipType=membershipType;
    }
    public String id(){
        return id;
    }
    public String name(){
        return name;
    }
    public MembershipType membershipType(){
        return membershipType;
    }
    public void addHistory(BorrowRecord record){
        history[historyCount++]=record;
    }
    public BorrowRecord[] history(){
        return Arrays.copyOf(history, historyCount);
    }
    @Override
    public String toString(){
        return "Member{id: '"+id+"', name: '"+name+"', membershipType: '"+membershipType+"'}";
    }
 }
class InMemoryBookRepository   implements BookRepository {
    private Book[] books=new Book[100];
    private int count=0;
    @Override
    public void add(Book b){
        books[count++]=b;
    }
    @Override
    public Book findByIsbn(String isbn){
        for(int i=0;i<count;i++){
            if(books[i]!=null && books[i].isbn().equals(isbn)){
                return books[i];
            }
        }
        return null;
    }
    @Override
    public Book[] search(String query){
        Book[] result=new Book[count];
        int index=0;
        for(int i=0;i<count;i++){
            if(books[i]!=null && (books[i].title().toLowerCase().contains(query.toLowerCase()) || books[i].author().toLowerCase().contains(query.toLowerCase()))){
                result[index++]=books[i];
            }
        }
        return Arrays.copyOf(result, index);
    }
    @Override
    public Book[] getAll(){
        Book[] result=new Book[count];
        int index=0;
        for(int i=0;i<count;i++){
            if(books[i]!=null){
                result[index++]=books[i];
            }
        }
        return Arrays.copyOf(result, index);
    }
    @Override
    public boolean remove(String isbn){
        for(int i=0;i<count;i++){
            if(books[i]!=null && books[i].isbn().equals(isbn)){
                for(int j=i;j<count-1;j++){
                    books[j]=books[j+1];
                }books[count-1]=null;
                count--;
                return true;
            }
        }
        return false;
    }
}
class InMemoryMemberRepository implements MemberRepository {
    private Member[] members=new Member[100];
    private int count=0;
    @Override
    public void register(Member m){
        members[count++]=m;
    }
    @Override
    public Member findById(String id){
        for(int i=0;i<count;i++){
            if(members[i]!=null && members[i].id().equals(id)){
                return members[i];
            }
        }
        return null;
    }
    @Override
    public Member[] getAll(){
        Member[] result=new Member[count];
        int index=0;
        for(int i=0;i<count;i++){
            if(members[i]!=null){
                result[index++]=members[i];
            }
        }
        return Arrays.copyOf(result, index);
    }
}
 
// Custom Exceptions
class LibraryException extends RuntimeException {
    public LibraryException(String message){
        super(message);
    }
 }
class BookNotFoundException extends LibraryException {
    public BookNotFoundException(){
        super("Book not found");
    }
 }
class MemberNotFoundException extends LibraryException {
    public MemberNotFoundException(){
        super("Member not found");
    }
 }
class BorrowLimitExceededException extends LibraryException {
    public BorrowLimitExceededException(){
        super("Borrow Limit Exceeded");
    }
 }
class BookAlreadyBorrowedException extends LibraryException {
    public BookAlreadyBorrowedException(){
        super("Book is already borrowed");
    }
 }

// Service — orchestrates everything
class LibraryService {
    private final BookRepository books;
    private final MemberRepository members;
    private BorrowRecord[] borrowRecords=new BorrowRecord[100];
    private int borrowCount=0;
    LibraryService(BookRepository books, MemberRepository members) {
        this.books=books;
        this.members=members;
     }
    void borrowBook(String memberId, String isbn)  {
        Member member=members.findById(memberId);
        if(member==null) throw new MemberNotFoundException();
        Book book=books.findByIsbn(isbn);
        if(book==null) throw new BookNotFoundException();
        int limit=member.membershipType()==MembershipType.BASIC?3:5;
        int count=borrowCount(memberId);
        if(count>=limit) throw new BorrowLimitExceededException();
        if(isBookBorrowed(isbn)) throw new BookAlreadyBorrowedException();
        borrowRecords[borrowCount++]=new BorrowRecord(memberId, isbn, java.time.LocalDate.now());
        System.out.println("Book titled '" + book.title() + "' is borrowed by "+member.name());
     }
    void returnBook(String memberId, String isbn)  {
        Member member=members.findById(memberId);
        if(member==null) throw new MemberNotFoundException();
        Book book=books.findByIsbn(isbn);
        if(book==null) throw new BookNotFoundException();
        for(int i=0;i<borrowCount;i++){
            if(borrowRecords[i].memberId().equals(memberId) && borrowRecords[i].isbn().equals(isbn)){
                for(int j=i;j<borrowCount-1;j++){
                    borrowRecords[j]=borrowRecords[j+1];
                }borrowRecords[borrowCount-1]=null;
                borrowCount--;
                System.out.println("Book titled '" + book.title() + "' is returned by "+member.name());
                return;
            }
        }
        throw new LibraryException("No record found for member "+memberId+" borrowing book "+isbn);
     }
    BorrowRecord[] getCurrentBorrowedBooks()               {
        return Arrays.copyOf(borrowRecords, borrowCount);
    }
    BorrowRecord[] getOverdueBooks()               {
        java.time.LocalDate today=java.time.LocalDate.now();
        BorrowRecord[] overdue=new BorrowRecord[borrowCount];
        int index=0;
        for(int i=0;i<borrowCount;i++){
            if(borrowRecords[i].borrowDate().plusDays(14).isBefore(today)){
                overdue[index++]=borrowRecords[i];
            }
        }
        return Arrays.copyOf(overdue, index);
     }
     private boolean isBookBorrowed(String isbn){
        for(int i=0;i<borrowCount;i++){
            if(borrowRecords[i].isbn().equals(isbn)){
                return true;
            }
        }
        return false;
     }
     private int borrowCount(String memberId){
        int count=0;
        for(int i=0;i<borrowCount;i++){
            if(borrowRecords[i].memberId().equals(memberId)){
                count++;
            }
        }
        return count;
     }
}
 
// Main app
public class LibraryManagementSystem { 
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    BookRepository bookRepo=new InMemoryBookRepository();
    MemberRepository memberRepo=new InMemoryMemberRepository();
    LibraryService service=new LibraryService(bookRepo, memberRepo);
    while(true){
        System.out.println("\n--- Library Management System ---");
        System.out.println("1. Add Book");
        System.out.println("2. List Books");
        System.out.println("3. Search Book");
        System.out.println("4. Register Member");
        System.out.println("5. Borrow Book");
        System.out.println("6. Return Book");
        System.out.println("7. List Borrowed Books");
        System.out.println("8. List Overdue Books");
        System.out.println("9. Exit");
        System.out.print("Choose option: ");
        int choice=Integer.parseInt(sc.nextLine());
        try{
            switch(choice){
                case 1 -> {
                    System.out.print("ISBN: ");
                    String isbn=sc.nextLine();
                    System.out.print("Title: ");
                    String title=sc.nextLine();
                    System.out.print("Author: ");
                    String author=sc.nextLine();
                    System.out.print("Genre: ");
                    String genre=sc.nextLine();
                    System.out.print("Year: ");
                    int year=Integer.parseInt(sc.nextLine());
                    bookRepo.add(new Book(isbn, title, author, genre, year));
                    System.out.println("Book added successfully!");
                }
                case 2 -> {
                    Book[] books=bookRepo.getAll();
                    if(books.length==0){
                        System.out.println("No books available.");
                        break;
                    }
                    for(Book b:books){
                        System.out.println(b);
                    }
                }
                case 3 -> {
                    System.out.print("Search query: ");
                    String query=sc.nextLine();
                    Book[] results=bookRepo.search(query);
                    if(results.length==0){
                        System.out.println("No books found matching the query.");
                        break;
                    }
                    for(Book b:results){
                        System.out.println(b);
                    }
                }
                case 4 -> {
                    System.out.print("Member ID: ");
                    String id=sc.nextLine();
                    System.out.print("Name: ");
                    String name=sc.nextLine();
                    System.out.print("Membership Type (BASIC/PREMIUM): ");
                    MembershipType type=MembershipType.valueOf(sc.nextLine().toUpperCase());
                    memberRepo.register(new Member(id, name, type));
                    System.out.println("Member registered successfully!");
                }
                case 5 -> {
                    System.out.print("Member ID: ");
                    String memberId=sc.nextLine();
                    System.out.print("Book ISBN: ");
                    String isbn=sc.nextLine();
                    service.borrowBook(memberId, isbn);
                }
                case 6 -> {
                    System.out.print("Member ID: ");
                    String memberId=sc.nextLine();
                    System.out.print("Book ISBN: ");
                    String isbn=sc.nextLine();
                    service.returnBook(memberId, isbn);
                }
                case 7 -> {
                    BorrowRecord[] borrowed=service.getCurrentBorrowedBooks();
                    if(borrowed.length==0){
                        System.out.println("No books currently borrowed.");
                        break;
                    }
                    for(BorrowRecord record : borrowed){
                        Book book=bookRepo.findByIsbn(record.isbn());
                        Member member=memberRepo.findById(record.memberId());
                        System.out.println(member.name()+" has borrowed '"+book.title()+"' on "+record.borrowDate());
                    }
                }
                case 8 -> {
                    BorrowRecord[] overdue=service.getOverdueBooks();
                    if(overdue.length==0){
                        System.out.println("No overdue books.");
                        break;
                    }
                    for(BorrowRecord record : overdue){
                        Book book=bookRepo.findByIsbn(record.isbn());
                        Member member=memberRepo.findById(record.memberId());
                        System.out.println(member.name()+" has overdue book '"+book.title()+"' borrowed on "+record.borrowDate());
                    }
                }
                case 9 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }catch(LibraryException e){
            System.out.println("Error: "+e.getMessage());
        }
    } 
}
}