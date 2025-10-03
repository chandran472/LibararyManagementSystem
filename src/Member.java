import java.util.*;

class Member {
    String name;
    String id;
    List<Book> borrowedBooks = new ArrayList<Book>();
    Library library;

    public Member(String id,String name,Library library)
    {
        this.id = id;
        this.name = name;
        this.library = library;
    }

    public void borrowBook(String title)
    {
        if(borrowedBooks.size() <= 5)
        {
            for(Book book : library.books)
            {
                if(title.equalsIgnoreCase(book.title) && book.isAvailable)
                {
                    System.out.println("Book Borrowed Successfully");
                    book.isAvailable = false;
                    borrowedBooks.add(book);
                    return;
                }
            }
            System.out.println("Book Not Available!");
        }
        else {
            System.out.println("You Reached Your Limit! Return The Old Books And Then Borrow");
        }
    }

    public void returnBook(String title)
    {
        for(Book book : library.books)
        {
            if(title.equalsIgnoreCase(book.title) && !book.isAvailable)
            {
                System.out.println("Book Returned Successfully");
                book.isAvailable = true;
                borrowedBooks.remove(book);
                return;
            }
        }
        System.out.println("Book Not Found! Enter the Title Correctly");
    }

    public String toString()
    {
        return "Id :"+id+", Name : "+name+", Borrowed Books : "+borrowedBooks.size();
    }
}
