package p1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, List<String>> moodMap = new HashMap<>();
        moodMap.put("happy", Arrays.asList("Happy - Pharrell", "Good Life - OneRepublic", "Uptown Funk"));
        moodMap.put("sad", Arrays.asList("Someone Like You", "Let Her Go", "Fix You"));
        moodMap.put("energetic", Arrays.asList("Eye of the Tiger", "Can't Hold Us", "Stronger"));
        moodMap.put("relaxed", Arrays.asList("Weightless", "Sunset Lover", "Bloom"));

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mood (happy/sad/energetic/relaxed): ");
        String mood = sc.nextLine().toLowerCase();

        List<String> songs = moodMap.getOrDefault(mood, Collections.emptyList());
        if (songs.isEmpty()) {
            System.out.println("Sorry, no songs found for that mood.");
        } else {
            System.out.println("Recommended songs:");
            songs.forEach(song -> System.out.println("- " + song));
        }
    }
}

