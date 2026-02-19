package week05;

import java.util.Arrays;

public class StringUtils {
    public String reverse(String s){
        StringBuilder sb = new StringBuilder();
        for(int i=s.length()-1;i>=0; i--){
            char c=s.charAt(i);
            sb.append(c);
        }
        return sb.toString();

    }
    public static String explode(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<s.length(); i++){
            String sub = s.substring(0,i+1);
            sb.append(sub);
        }
        return sb.toString();

    }

    public static String sort(String s){
        char[] c_array = s.toCharArray();
        Arrays.sort(c_array);
        return new String(c_array);
    }

    public static boolean isAnagram(String str1, String str2) {
    
        String sorted1 = sort(str1);
        String sorted2 = sort(str2);
        
        return sorted1.equals(sorted2);
    }

    public static String mixWords(String sentence) {

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (word.length() > 1) {
                char[] chars = word.toCharArray();
                char temp = chars[0];
                chars[0] = chars[chars.length - 1];
                chars[chars.length - 1] = temp;
                result.append(new String(chars));
            } else {
                result.append(word);
            }

            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }
    public static void main(String[] args){
        String s1 = "Hello";
        s1 = "Hi";
        StringUtils utils = new StringUtils();
        System.out.println("Reversed: " + utils.reverse(s1));
        System.out.println("Exploded: " + explode(s1));
        System.out.println("Sorted: " + sort(s1));

        String word1 = "listen";
        String word2 = "silent";
        System.out.println(isAnagram(word1, word2));

        String sentence = "This is PP2 Fall 2021";
        System.out.println("Input:  " + sentence);
        System.out.println("Output: " + mixWords(sentence));

    }
}