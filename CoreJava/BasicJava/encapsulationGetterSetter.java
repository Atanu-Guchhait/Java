class Book{
    private String authorName;  //private keyword for private data
    private int chapter;

    public String getAuthorName() {
    return authorName;
}
//setter to set data
public void setAuthorName(String authorName) {
    this.authorName = authorName;
}

//getter to get data
public int getChapter() {
    return chapter;
}

public void setChapter(int chapter) {
    this.chapter = chapter;
}

    public void Details(){
        System.out.println(authorName + " " + chapter);
    }
}

public class Demo {
    public static void main(String []args){
        Book obj = new Book();
        obj.setAuthorName("Atanu");
        String n1 = obj.getAuthorName();
        
        obj.Details();
       
    }
}

        
        
