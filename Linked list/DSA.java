public class DSA 
{
    public static void main(String[] args) 
    {
        Q1 sortedlistone1 = new Q1();

        sortedlistone1.insertAtStart(100);
        sortedlistone1.insertAtStart(90);
        sortedlistone1.insertAtStart(80);
        sortedlistone1.insertAtStart(70);
        sortedlistone1.insertAtStart(60);
        sortedlistone1.insertAtStart(50);
        sortedlistone1.printAllNodes();

        Q1 sortedlistone2 = new Q1();

        sortedlistone2.insertAtStart(95);
        sortedlistone2.insertAtStart(85);
        sortedlistone2.insertAtStart(75);
        sortedlistone2.insertAtStart(65);
        sortedlistone2.printAllNodes(); 
        
        Q1 mergeList = Q1.mergeLists(sortedlistone1, sortedlistone2);
        mergeList.printAllNodes();
        
    }

    public static void test2()
    {
        Q1 newnode = new Q1();
        // Singlylinkedlist luckynumbers = new Singlylinkedlist();
        
        newnode.insertAtStart(100);
        newnode.printAllNodes();
        
        System.out.println("\nis loop present ? " + newnode.isloopfound());

        newnode.insertAtStart(101);
        newnode.printAllNodes();
        
        newnode.insertAtStart(102);
        newnode.printAllNodes();

        newnode.insertAtStart(103);
        newnode.printAllNodes();
        
        // newnode.createaloop();
        // System.out.println("\nis loop present ? " + newnode.isloopfound());

        // System.out.println("\n"+newnode.getMiddleNodeValue());

        Node firstnode = newnode.getNodeAtStartAndRemoveit();
        newnode.printAllNodes();

        System.out.println("\nNode which is extarcted has a data = "+firstnode.data);
        
    }

    public static void test1()
    {
        Singlylinkedlist singlylist = new Singlylinkedlist();
        Singlylinkedlist luckynumbers = new Singlylinkedlist();

        singlylist.printAllNodes();
        singlylist.searchElement(100);

        singlylist.insertAtStart(100);
        singlylist.printAllNodes();

        singlylist.insertAtStart(101);
        singlylist.printAllNodes();

        luckynumbers.insertAtStart(10);
        luckynumbers.printAllNodes();

        singlylist.insertAtStart(102);
        singlylist.printAllNodes();

        luckynumbers.insertAtStart(20);
        luckynumbers.printAllNodes();

        luckynumbers.insertAtEnd(1);
        luckynumbers.printAllNodes();

        singlylist.insertAtPosition(1022, 4);
        singlylist.printAllNodes();

        luckynumbers.insertAtPosition(50, -1);
        luckynumbers.printAllNodes();

        luckynumbers.insertAtPosition(50, 0);
        luckynumbers.printAllNodes();

        singlylist.insertAtPosition(1011, 3);
        singlylist.printAllNodes();

        singlylist.insertAtPosition(1011, 7);
        singlylist.printAllNodes();

        singlylist.searchElement(100);
        singlylist.searchElement(1001);

        luckynumbers.deleteAtposition(3);
        luckynumbers.printAllNodes();
        
        singlylist.deleteAtposition(3);
        singlylist.printAllNodes();

        luckynumbers.deleteAtposition(1); 
        luckynumbers.printAllNodes();

        luckynumbers.deleteAtposition(1); 
        luckynumbers.printAllNodes();

        luckynumbers.deleteAtposition(1); 
        luckynumbers.printAllNodes();
    }
    
}
