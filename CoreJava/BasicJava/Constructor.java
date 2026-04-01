class Book{
    private String authorName;
    private int chapter;

    Book(){
        System.out.println("This is Zero parameterized by programmer ");
    }

    Book(String authorName,int chapter){
        this.authorName=authorName;
        this.chapter=chapter;
    }
   public void Details(){
    System.out.println(authorName +" " + chapter);
   }

}

public class Constructor{
    public static void main(String []args){

        Book obj1=new Book();
        obj1.Details();

        Book obj = new Book("Atanu",12);
        obj.Details();

        
    }
}

