import java.util.*;

public class W2A2junasa {
    public static void main(String[] args) {
      ArrayList<String> studentslist = new ArrayList<>();
      
      studentslist.add("Alex");
      studentslist.add("Bea");
      studentslist.add("Carlo");
      
      System.out.println("Student list:");
      for (int i = 0; i < studentslist.size(); i++) {
          System.out.println((i + 1) + ". " + studentslist.get(i));
          
          
      }
      
      studentslist.set(1, "Bianca");
      System.out.println("\nAfter updating the second name:");
      System.out.println(studentslist);
      
      
      System.out.println("\nIs Carlo in the list? "
                        + studentslist.contains("Carlo"));
                        
                        
    }
}