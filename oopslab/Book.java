class Book {
    int bookid;
    String title;
    float price;
    String author;
    static int totalBooks=0;
    Book(int bid,String t, String s, float p){
        bookid=bid;
        title=t;
        author=s;
        price=p;
        totalBooks++;
    }
    void display(){
        System.out.println("Bookid: "+bookid);
        System.out.println("Title: "+title);
        System.out.println("Author: "+author);
        System.out.println("Price: "+price);
    }
    void search(int id){
        if(bookid==id)
            System.out.println("Book found");
        else
            System.out.println("Not found");
    }
    void search(int id,String bname){
        if(bookid==id && title.equalsIgnoreCase(bname))
            System.out.println("Book found");
        else
            System.out.println("Not found");
    }
    Book findcostlier(Book b){
        if(price>b.price)
            return this;
        else
            return b;
    }
    public static void main(String[] args) {
        Book b1=new Book(101,"Java","James",450);
        Book b2=new Book(102,"C","Richard",550);
        Book b3=new Book(103,"C++","Jhon",600);
        b1.display();
        b2.display();
        b3.display();
        b1.search(101);
        b2.search(102,"Java");
        System.out.println(b1.findcostlier(b2));
        System.out.println(Book.totalBooks);
    }
}
