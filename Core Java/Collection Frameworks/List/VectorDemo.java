import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {

        // 1. Create Vector
        Vector<String> v = new Vector<>();


        // 2. add()
        v.add("Java");
        v.add("Python");
        v.add("C++");
        v.add("Java");   // duplicate
        v.add(null);     // null allowed

        System.out.println("After add(): " + v);

        // 3. addElement() (legacy method)
        v.addElement("Spring");
        System.out.println("After addElement(): " + v);



        // 4. get()
        System.out.println("Element at index 2: " + v.get(2));

        // 5. set()
        v.set(1, "Django");
        System.out.println("After set(): " + v);



        // // 6. remove()
        v.remove(3);
        System.out.println("After remove(index): " + v);

        // // 7. removeElement()
        v.removeElement("Java");   // removes first occurrence
        System.out.println("After removeElement(): " + v);

        // 8. size()
        System.out.println("Size of vector: " + v.size());

        // 9. contains()
        System.out.println("Contains Python? " + v.contains("Python"));

        // 10. Iteration
        System.out.println("Iterating elements:");
        for (String s : v) {
            System.out.println(s);
        }

        // 11. clear()
        v.clear();
        System.out.println("After clear(): " + v);
    }
}


/*
Assignment : 
1.  Program 

Write a Java program to:
Store 5 student names as a user
Display all names
Remove one name
Print final list



2. Contact List

Imagine a mobile phone contact list:
You frequently search contacts by index or name
You rarely insert/delete in between
add new contact, search , and delete also



3. Real-Life Example: Train Reservation Waiting List

Passengers are added and removed frequently
Insertions happen at start, middle, or end


4. Real-Life Example: Banking System

Multiple users access the system at the same time
Data safety is important

suppose,
if add money 1000, withdraw 500, deposite 3000 at same time
*/