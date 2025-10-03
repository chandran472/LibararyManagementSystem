import java.util.*;
public class Library {
    List<Book> books = new ArrayList<Book>();
    List<Member> members = new ArrayList<Member>();
    static int memberId = 1;

    Member addMember(String name,Library library)
    {
        String id = "L"+memberId;
        Member member = new Member(id,name,library);
        members.add(member);
        System.out.println("Added Successfully!");
        return member;
    }

    Optional<Member> login(String id)
    {
        Optional<Member> member;
        member = members.stream()
                .filter((member1 -> member1.id.equals(id)))
                .findFirst();
        return member;
    }

    void displayAllBooks()
    {
       if(!books.isEmpty())
       {
           System.out.println("----------Library Books----------");
           for(Book book : books)
           {
               System.out.println(book);
           }
       }
       else {
           System.out.println("No Books Available!");
       }
    }

    void displayAllMembers()
    {
        if(!members.isEmpty())
        {
            System.out.println("----------Library Members----------");
            for(Member member : members)
            {
                System.out.println(member);
            }
        }
        else {
            System.out.println("No Members Available!");
        }
    }
}
