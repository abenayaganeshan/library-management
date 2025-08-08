public class Main{
    public static void main(String[] args){
        BorrowedBooks obj =new BorrowedBooks("abe","may 18","crime/thriller","The Silent Patient","Alex michealedes");
         BorrowedBooks obj1=new BorrowedBooks("Dhanalakshmi","17 oct","Science fiction","The journey to the center of the Earth","Jules Verne");
         BorrowedBooks obj2=new BorrowedBooks("Dhanalakshmi","17 oct","Science fiction","The journey to the center of the Earth","Jules Verne");

        Item[] arr=new Item[3];
       arr[0]=obj;
        arr[1]=obj1;
        arr[2]=obj2;
        for(Item m : arr){
            System.out.println("borrowed book : ");
            m.display();
        }
    }
}