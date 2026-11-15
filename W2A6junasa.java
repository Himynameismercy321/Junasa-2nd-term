import java.util.*;

public class W2A6junasa {
   
   
    public static void main(String[] args) {
        ArrayList<Integer> scores = new ArrayList<>();
        
        scores.add(85);
        scores.add(92);
        scores.add(78);
        scores.add(90);
        scores.add(88);
        
        
        int total = 0;
        int countAtleast85 = 0;
        
        
        for (int i = 0; i < scores.size(); i++) {
            int score = scores.get(i);
            total += score;
            if (score >= 85) {
                countAtleast85++;
            }
        }
  
        double average = (double) total / scores.size();
        
        
        System.out.println("scores: " + scores);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Scores at least 85: " + countAtleast85);
        
        

    }
}