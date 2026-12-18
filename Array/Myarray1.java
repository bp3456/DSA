public class Myarray1 
{
    public static void main(String[] args) 
    {   //memory created
        Arrayoperrations myArray = new Arrayoperrations();

        System.out.println("initial array");
        myArray.printElements();

        myArray.insertAtEnd(10);
        myArray.insertAtEnd(20);

        System.out.println("after inserting 10 and 20");

        myArray.printElements();

        myArray.insertAtAtStart(5);

        System.out.println("\n After inseting 5 at the start");
        myArray.printElements();

        myArray.insertAtPosition(2, 15);

        System.out.println("\n After inseting 100 at the position 2");
        myArray.printElements();

        //invalid positions
        myArray.insertAtPosition(-1, 99);
        myArray.insertAtPosition(7, 99);
        System.out.println("After inserting invalid position");
        myArray.printElements();

        //Array full
        myArray.insertAtEnd(30);
        myArray.insertAtAtStart(1);
        myArray.insertAtPosition(2, 30);

        myArray.printElements();

        //**********deletion******************
        //int array[] = {10,30,40,50,60};
        myArray.deleteFromEnd();
        System.out.println("After deleting from end");
        myArray.printElements();

        myArray.delteFromStart();
        System.out.println("After deleting from start");
        myArray.printElements();

        myArray.deleteFromAnyPosition(2);
        System.out.println("After deleting at any position");
        myArray.printElements();

    }
    
}
