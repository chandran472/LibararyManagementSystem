class Book {
    String title;
    String author;
    String genre;
    boolean isAvailable;

    public Book(String title,String author,String genre)
    {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;
    }

    public String toString()
    {
        return "Title : "+title+", Author : "+author+", Genre : "+genre+", Available : "+isAvailable;
    }
}
