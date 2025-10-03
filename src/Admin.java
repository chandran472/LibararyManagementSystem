import java.util.*;
class Admin {
    String name = "admin";
    String password = "admin@123";
    Scanner scan = new Scanner(System.in);
    static int memberIdCounter = 1;
    Library library;
    public Admin(Library library)
    {
        this.library = library;
    }

    public void addBook()
    {
        System.out.print("Enter Book Title : ");
        String title = scan.nextLine();
        System.out.print("Enter Author Name : ");
        String author = scan.nextLine();
        System.out.print("Enter Genre : ");
        String genre = scan.nextLine();
        Book book = new Book(title,author,genre);
        library.books.add(book);
        System.out.println("Book Added Successfully! \n"+book);
    }

    public void removeBook(String title) {
        for (int i = 0; i < library.books.size(); i++) {
            if (library.books.get(i).title.equalsIgnoreCase(title)) {
                library.books.remove(i);
                System.out.println("Book Removed Successfully!");
                return;
            }
        }
        System.out.println("Book Not Found!");
    }


    public void updateBook(String title)
    {
        Optional<Book> bookUpdate = library.books.stream()
                .filter((book) -> book.title.equalsIgnoreCase(title))
                .findFirst();

        if (bookUpdate.isPresent())
        {
            Book book = bookUpdate.get();
            System.out.print("Enter New Author : ");
            String author = scan.nextLine();
            System.out.print("Enter New Genre : ");
            String genre = scan.nextLine();
            book.author = author;
            book.genre = genre;
            System.out.println("Book Updated Successfully! \n"+book);
        }
        else {
            System.out.println("Book Not Found!");
        }
    }

    public void addMember()
    {
        System.out.print("Enter Member Name : ");
        String name = scan.nextLine();
        String id = "A"+memberIdCounter++;
        Member member = new Member(id,name,library);
        library.members.add(member);
        System.out.println("Member Added Successfully!");
    }
}