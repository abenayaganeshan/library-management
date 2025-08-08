public class BorrowedBooks extends Book{
    private String borrowerName;
    private String dueDate;
    public BorrowedBooks(String borrowerName,String dueDate,String genre,String title,String author){
        super(genre,title,author);
        this.borrowerName=borrowerName;
        this.dueDate=dueDate;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
    void displayDetails(){
        super.display();
        System.out.println("The borrower name is : " + borrowerName);
        System.out.println("The due date is : " + dueDate);
    }


}
