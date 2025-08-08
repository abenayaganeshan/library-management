abstract class Item {
    private String title;
    private String author;
    public Item(String title,String author){
        this.title=title;
        this.author=author;
    }
    abstract void display();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

