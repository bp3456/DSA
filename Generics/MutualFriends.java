import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class MutualFriends 
{
    public static void main(String[] args) 
    {
        ArrayList<String> list1 = new ArrayList<String>();
        ArrayList<String> list2 = new ArrayList<String>();

        list1.add("danush");
        list1.add("haru");
        list1.add("guru");
        list1.add("aditya");
        System.out.println(list1);

        list2.add("harish");
        list2.add("ramesh");
        list2.add("Mahesh");
        list2.add("Aditya");
        System.out.println(list2);

        ArrayList<String> mutualFriends = getMutualFriends(list1,list2);
        System.out.println(mutualFriends);

        ArrayList<String> mutualFriends1 = getMutualFriendsFast(list1,list2);
        System.out.println(mutualFriends1);

        ArrayList<String> mutualFriends2 = getMutualFriendsFastV2(list1,list2);
        System.out.println(mutualFriends2);

    }

    public static  ArrayList<String> getMutualFriends(ArrayList<String> friendslist1,
                                           ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends = new ArrayList<>();
        for(int i = 0; i<friendslist1.size(); i++)
        {
            String name1 = friendslist1.get(i);
            for(int j=0; j<friendslist2.size(); j++)
            {
                String name2 = friendslist2.get(j);
                if(name1.equalsIgnoreCase(name2))
                {
                    mutualfriends.add(friendslist2.get(j));
                }
            }
        }
        return mutualfriends;

    }

    public static  ArrayList<String> getMutualFriendsV2(ArrayList<String> friendslist1,
                                           ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends = new ArrayList<>();
        for (String name1 : friendslist1) 
        {
            for (String name2 : friendslist2) 
            {
                if(name1.equalsIgnoreCase(name2))
                {
                    mutualfriends.add(name1);
                }
            }
        }
        return mutualfriends;

    }

    public static  ArrayList<String> getMutualFriendsFast(ArrayList<String> friendslist1,
                                           ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends = new ArrayList<>();
        HashSet<String> list1Set = new HashSet<String>();
        for (String name1 : friendslist1) 
        {
            list1Set.add(name1.toLowerCase());
        }

        for(String name2 : friendslist2)
        {
            if(list1Set.contains(name2.toLowerCase()))
            {
                mutualfriends.add(name2);
            }
        }
        return mutualfriends;

    }

    public static  ArrayList<String> getMutualFriendsFastV2(ArrayList<String> friendslist1,
                                           ArrayList<String> friendslist2)
    {
        ArrayList<String> mutualfriends = new ArrayList<>();
        HashMap<String,Integer> list1Map = new HashMap<String,Integer>();
        for (String name1 : friendslist1) 
        {
            list1Map.put(name1.toLowerCase(),1);
        }

        for(String name2 : friendslist2)
        {
            if(list1Map.containsKey(name2.toLowerCase()))
            {
                mutualfriends.add(name2);
            }
        }
        return mutualfriends;

    }


    
}
