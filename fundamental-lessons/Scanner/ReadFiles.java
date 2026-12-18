import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class ReadFiles {
    public static void printFirstRecord(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        System.out.println("Enter a name and a score");

        String name = s.next();
        int score = s.nextInt();
        //Ada 92

        System.out.println(name + " scored " + score);

        s.close();
    }

    public static void printAllLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        // loop over all the lines
        while (s.hasNext()) {
            System.out.println(s.next());
        }
        s.close();
    }

    public static boolean fileContains(String filename, String target) throws IOException {
        Scanner s = new Scanner(new File(filename));
        while (s.hasNext()) if (s.next().equals(target)) {s.close(); return true;}
        s.close();
        return false;
    }

    public static int countLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while (s.hasNext()) {
            s.nextLine();
            count++;
        }

        s.close();

        return count;
    }

    public static int countTokens(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while (s.hasNext()) {
            s.next();
            count++;
        }

        s.close();

        return count;
    }

    public static int countTokensLongerThan(String filename, int length) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while (s.hasNext()) {
            if (s.next().length() > length) count++;
        }
         s.close();

        return count;
    }

    public static String topStudent(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        String highestName = "";
        int highestScore = 0;

        while (s.hasNext()) {
            String currentName = s.next();
            int currentScore = s.nextInt();

            if (currentScore > highestScore) {
                highestScore = currentScore;
                highestName = currentName;
            }
        }
        
        s.close();

        return highestName;
    }


    public static void printRecords(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        while (s.hasNext()) {
            // STORE THE WHOLE LINE AS ONE STRING
            String line = s.nextLine();
            String[] parts = line.split(" ");

            String name = parts[0];
            int score = Integer.parseInt(parts[1]);

            System.out.println(name + " -> " + (score+3) + " with curve");
        }

        s.close();
    }

    public static ArrayList<Integer> readScores(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        ArrayList<Integer> scores = new ArrayList<Integer>();

        while (s.hasNext()){
            s.next();
            int score = s.nextInt();

            scores.add(score);
        }

        s.close();

        return scores;
    }

    public static double average(ArrayList<Integer> list) {
        int total = 0;
        for (int i : list) total += i;
        return (double) total / list.size();
    }

    public static ArrayList<String> passing(String filename, int cutoff) throws IOException {
        Scanner s = new Scanner(new File(filename));

        ArrayList<String> names = new ArrayList<>();

        while(s.hasNext()) {
            String name = s.next();
            int score = s.nextInt();

            if (score >= cutoff) names.add(name);
        }

        s.close();
        return names;
    }

    public static double recieptTotal(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        double total = 0;

        while(s.hasNext()) {
            String item = s.next();
            double price = s.nextDouble();
            int amount = s.nextInt();

            double cost = price * amount;
            total += cost;
            System.out.println(item + ": " + cost);
        }

        s.close();

        System.out.println(total);
        return total;
    }

    public static ArrayList<String> deadParts(String filename, String givenCat) throws IOException {
        Scanner s = new Scanner(new File(filename));

        ArrayList<String> deadCategory = new ArrayList<>();

        while(s.hasNext()) {
            String item = s.next();
            String cat = s.next();
            boolean working = s.nextBoolean();

            System.out.println(item + " [" + cat + "] " + (working ? "OK" : "DEAD"));

            if (cat.equals(givenCat) && !working) {
                deadCategory.add(item);
            }
        }

        s.close();
        System.out.println(deadCategory);
        return deadCategory;
    }
}
