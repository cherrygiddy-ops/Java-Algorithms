package StringManipulations;

import java.util.*;

public class StringManipulations {

    public static int getNumberVowels(String string){
        Set<Character> vowels = new HashSet<>(List.of('a', 'e', 'i', 'o', 'u'));
        int count =0;
        for (var ch:string.toCharArray()){
            if (vowels.contains(ch))
                count++;
        }
        return count;
    }
    public static String reverse(String string){
       return  new StringBuilder().append(string).reverse().toString();
    }
    public static String reverseWords(String string){
        var words = string.split(" ");
        var reversedWords =  new StringBuilder();


        for (var i =words.length-1;i>=0;i--)
            reversedWords.append(words[i]).append(" ");
        return reversedWords.toString().trim();
    }

    public static String reverseWordsUsingModern(String string){
        var words = string.split(" ");
       Collections.reverse(Arrays.asList(words));
      return String.join(" ",words);
    }
    public static boolean areRotations (String str1,String str2){
       return str2.length()==str1.length() && (str1+str1).contains(str2);
    }
    public static String capitilizeWords(String sentence){
        var words =sentence.trim().split(" ");
        //System.out.println(Arrays.toString(words));
        var builder = new  StringBuilder();
        for (var word:words){
            if (word.isEmpty())continue;
           var newword= word.trim().substring(0,1).toUpperCase().concat(word.substring(1).toLowerCase());
           builder.append(newword).append(" ");
        }
        return builder.toString();
    }

    public static boolean areAnagram (String str1,String str2) {
        /**
         * Detect if two strings are anagram of each other. A string is an
         * anagram of another string if it has the exact same characters in any
         * order.
         */
        Set<Character>set = new HashSet<>();
        for (var ch:str1.toCharArray())
            set.add(ch);
        for (var ch:str2.toCharArray())
            if (!set.contains(ch)) return false;
        return true;
    }
    //O(N LOG N)
    public static boolean areAnagram2 (String str1,String str2) {

        if (str1==null || str2 ==null ||str1.length() != str2.length()) return false;
        //O(N)
        var array1 =str1.toLowerCase().toCharArray();
        Arrays.sort(array1);//USING QUICKSORT -> O(N LOG N)

        var array2 =str2.toLowerCase().toCharArray();
        Arrays.sort(array2);

        return Arrays.equals(array1,array2);

    }
    //O(N)
    public static boolean areAnagram3UsingHistograph (String str1,String str2) {
        /**
         * Detect if two strings are anagram of each other. A string is an
         * anagram of another string if it has the exact same characters in any
         * order.
         */
          final int ENGLISH_APHABET_LETTERS = 26;
        str1=str1.toLowerCase();
        int [] frequencies = new int[ENGLISH_APHABET_LETTERS];
        //o(n)
        for (var i=0;i<str1.length();i++)
            frequencies[str1.charAt(i)-'a']++;
        str2 =str2.toLowerCase();
        //o(n)
        for (var i=0;i <str2.length();i++){
            int index = str2.charAt(i) - 'a';
            if (frequencies[index]==0) return false;
            frequencies[index]--;
        }
        return true;
    }
    public static boolean isPalindrome (String str1) {
        /**
         * If we read a palindrome string from
         * left or right, we get the exact same characters
         */
        var chars= str1.toCharArray();
        var left =0;
        var right =str1.length()-1;

        while (left <= right){
            if (chars[left] !=chars[right]) return false;
            left++;
            right--;
        }
        return true;
    }
}
