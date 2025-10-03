import java.util.*;
public class Main {
    public static void main(String[] args)
    {
        Library library = new Library();
        library.books.add(new Book("science","john","edu"));
        library.books.add(new Book("social","doe","edu"));


        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("----------Library Management System----------");
            System.out.print("\n1.Login As Admin\n2.Login As User\n3.New User\n4.Exit\nEnter Your Choice : ");
            int opt = scan.nextInt();
            scan.nextLine();
            switch (opt) {
                case 1:
                    Admin admin = new Admin(library);
                    System.out.print("Enter Name : ");
                    String name = scan.nextLine();
                    System.out.print("Enter Password : ");
                    String password = scan.nextLine();
                    if (name.equals(admin.name) && password.equals(admin.password)) {
                        System.out.println("Logged In As Admin!");
                        boolean adminLogged = true;
                        while (adminLogged) {
                            System.out.print("\n1.Add Book\n2.Update Book\n3.Remove Book\n4.Add Member\n5.Display Members\n6.Display Books\n7.Exit\nEnter Your Choice : ");
                            int ch = scan.nextInt();
                            scan.nextLine();
                            switch (ch) {
                                case 1:
                                    admin.addBook();
                                    break;
                                case 2:
                                    System.out.print("Enter book Title : ");
                                    String title = scan.nextLine();
                                    admin.updateBook(title);
                                    break;
                                case 3:
                                    System.out.print("Enter book Title : ");
                                    String title1 = scan.nextLine();
                                    admin.removeBook(title1);
                                    break;
                                case 4:
                                    admin.addMember();
                                    break;
                                case 5:
                                    library.displayAllMembers();
                                    break;
                                case 6:
                                    library.displayAllBooks();
                                    break;
                                case 7:
                                    System.out.println("Thank You! Login Out.....");
                                    adminLogged = false;
                                    break;
                            }
                        }
                    } else System.out.println("Invalid Credentials!");
                    break;

                case 2:
                    System.out.print("Enter Member Id : ");
                    String id = scan.nextLine();
                    Optional<Member> member = library.login(id);
                    if (member.isPresent()) {
                        Member mem = member.get();
                        System.out.println("Welcome Back " + mem.name);
                        boolean userLoggedIn = true;
                        while (userLoggedIn) {
                            System.out.print("\n1.Borrow Book\n2.Return Book\n3.Display Books\n4.Display Members\n5.Exit\nEnter Your Choice : ");
                            int ch = scan.nextInt();
                            scan.nextLine();
                            switch (ch) {
                                case 1:
                                    System.out.print("Enter Book Title : ");
                                    String title = scan.nextLine();
                                    mem.borrowBook(title);
                                    break;
                                case 2:
                                    System.out.print("Enter Book Title : ");
                                    String title1 = scan.nextLine();
                                    mem.returnBook(title1);
                                    break;
                                case 3:
                                    library.displayAllBooks();
                                    break;
                                case 4:
                                    library.displayAllMembers();
                                    break;
                                case 5:
                                    System.out.println("Thank You! Login Out.....");
                                    userLoggedIn = false;
                                    break;
                            }
                        }
                    } else {
                        System.out.println("Id Not Matched!");

                    }
                    break;

                case 3:
                    System.out.print("Enter Name : ");
                    String name1 = scan.nextLine();
                    Member member1 = library.addMember(name1, library);
                    boolean userLoggedIn = true;
                    while (userLoggedIn) {
                        System.out.print("\n1.Borrow Book\n2.Return Book\n3.Display Books\n4.Display Members\n5.Exit\nEnter Your Choice : ");
                        int ch = scan.nextInt();
                        scan.nextLine();
                        switch (ch) {
                            case 1:
                                System.out.print("Enter Book Title : ");
                                String title = scan.nextLine();
                                member1.borrowBook(title);
                                break;
                            case 2:
                                System.out.print("Enter Book Title : ");
                                String title1 = scan.nextLine();
                                member1.returnBook(title1);
                                break;
                            case 3:
                                library.displayAllBooks();
                                break;
                            case 4:
                                library.displayAllMembers();
                                break;
                            case 5:
                                System.out.println("Thank You! Login Out.....");
                                userLoggedIn = false;
                                break;
                            default:
                                System.out.println("Enter Valid Choice!");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank You! Exiting....");
                    return;
                default:
                    System.out.println("Enter Valid Choice");
            }
        }
    }
}
