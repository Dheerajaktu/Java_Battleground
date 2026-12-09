package streams.stringBasedCoding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class PracticeCodingThree {

    public static void main(String[] args) {
        // solutionOne();
        solutionTwo();
        solutionThree();
        solutionFour();
        solutionFive();
        solutionSix();
        solutionSeven();
        solutionEight();
        solutionNine();
        solutionTen();
        solutionEleven();
    }

    public static <T> void print(String func, T anyResult) {
        System.out.print("Function:: " + func + " Result:: " + anyResult);
    }

    public static void solutionOne() {
        String str = "hello";
        str.chars().forEach(ch -> System.out.println((char) ch));

        String str1 = "Lets play GTA6 Game";
        Arrays.stream(str1.split(" ")).forEach(ch -> System.out.println("S2::" + ch));
    }

    // 1. Find the frequency of each character
    public static void solutionTwo() {
        String str = "yeganpatchaldarula";

        Map<Character, Long> result = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(
                k -> k,
                Collectors.counting()));
        print("2 --> solutionTwo", result);
    }

    // 2. Find the first non-repeating character
    public static void solutionThree() {
        String str = "dheeraj";

        char result = str.chars().mapToObj(c -> (char) c)
                .filter(s -> str.indexOf(str) == str.lastIndexOf(str))
                .findFirst().orElseThrow(null);
        print("3 --> solutionThree", result);
    }

    // 3. Find duplicate characters
    public static void solutionFour() {
        String str = "programming";
        HashSet<Character> set = new HashSet<>();

        Set<Character> result = str.chars().mapToObj(c -> (char) c)
                .filter(c -> !set.add(c)).collect(Collectors.toSet());

        print("4 --> solutionFour", result);
    }

    // 4. Remove duplicate characters
    public static void solutionFive() {
        String str = "letshaveluck";

        /* Approach 1: Using Set */
        Set<Character> set = new HashSet<>();
        String res1 = str.chars().mapToObj(c -> (char) c)
                .filter(c -> !set.add(c))
                .map(String::valueOf)
                .collect(Collectors.joining());
        /* Approach 2: Using Distinct */
        String res2 = str.chars()
                .distinct()
                .mapToObj(c -> (char) c)
                .map(String::valueOf)
                .collect(Collectors.joining());
        print("5 A --> solutionFive", res1);
        print("5 B --> solutionFive", res2);
    }

    // 6. Check whether two Strings are anagrams
    public static void solutionSix() {
        String s1 = "listen";
        String s2 = "silent";

        if (s1.length() != s2.length()) {
            System.out.println("==False==");
        }

        String res1 = s1.chars().sorted().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());
        String res2 = s2.chars().sorted().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining());

        if (res1.equals(res2)) {
            print("6: solutionSix", true);
        } else {
            print("6: solutionSix", false);
        }
    }

    // 7. Count vowels in a String
    public static void solutionSeven() {
        String str = "Hello World";

        // Note: we can solve this problems using hashset too.
        Long res = str.toLowerCase().chars().filter(c -> "aeiou".indexOf(c) >= 0).count();
        print("7: solutionSeven", res);
    }

    // 8. Find the first repeated character
    public static void solutionEight() {
        String str = "mafiamudir";
        // Note - in traditional java we can solve this using linkedHashMap that
        // maintain insertion order with frequency count
        HashSet<Character> set = new HashSet<>();

        Character res = str.chars().mapToObj(c -> (char) c).filter(c -> !set.add(c)).findFirst().orElseThrow(null);
        print("8: solutionEight", res);
    }

    // 8-B :: Find first non-repeated character in the string
    public static void solutionEightB() {
        String str = "chamanjikichammach";
        
    }

    // 9. Find the longest word in a String
    public static void solutionNine() {
        String str = "you can find jdk28 new feartures here https://openjdk.org/projects/jdk/28/";
        // We need to using Arrays.stream here as we know that we can't apply stream
        // direct with java string
        String[] strArry = str.split("\\s");
        String res = Arrays.stream(strArry).max(Comparator.comparingInt(String::length)).orElseThrow(null);
        print("9: solutionNine", res);
    }

    // 10. Count the frequency of each char
    public static void solutionTen() {
        String str = "afganijalebikhaogekya";
        Map<Character, Long> res = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        print("10: solutionTen", res);
    }

    // 11. Count the frequency of each word
    public static void solutionEleven() {
        String str = "what the funcky style of coding lets have dinner tonight";
        String[] words = str.split("\\s");
        Map<String, Long> res = Arrays.stream(words).collect(Collectors.groupingBy(key -> key, Collectors.counting()));
        print("11: solutionEleven", res);
    }

}
