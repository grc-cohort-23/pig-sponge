import java.util.ArrayList;
import java.util.List;

public class Pig {

    /*
    * Create a method "pigLatin" that takes a string consisting of one or more 
    * all-lowercase words separated by spaces. It should return a new string 
    * converted to "pig Latin," where each word has its first letter moved to 
    * the back and the letters "ay" are added to the end of the word. However, 
    * words starting with a vowel (a, e, i, o, or u) should not be altered.
    *
    * Examples:
    *
    * pigLatin("something")  should return "omethingsay"
    * pigLatin("awesome")    should return "awesome" (words starting with a vowel should not be altered)
    * pigLatin("latin is a hard language")  should return "atinlay is a ardhay anguagelay"
    * pigLatin("y")  should return "yay"
    * pigLatin("e")   should return "e"
    */
    public static void main(String[] args) {
        // Test cases
        assertEqual(1, pigLatin("something"), "omethingsay");
        assertEqual(2, pigLatin("awesome"), "awesome");
        assertEqual(3, pigLatin("latin is a hard language"), "atinlay is a ardhay anguagelay");
        assertEqual(4, pigLatin("y"), "yay");
        assertEqual(5, pigLatin("e"), "e");
    }

  // Implement your solution here!
    public static String pigLatin(String sentence) {
        // Tranversing the String
        // us array as a storage for the word(s)
        // if char at [0] is not a vowel then
        //  
        // if string is a vowel then do nothing

        // Storage for sentence
        String[] words = sentence.split(" ");

        String result = "";
        
    for (String word : words) {

    result += pigLatinSingleWord(word);
      result += " ";
    
    
}

    // Remove the extra space at the end
    result = result.substring(0, result.length() - 1);
        return result;
    }

private static String pigLatinSingleWord(String word) {
    // if word starts with a vowel do nothing and return the word
    if (word.charAt(0) == 'a' 
        || word.charAt(0) == 'e' 
        || word.charAt(0) == 'i' 
        || word.charAt(0) == 'o' 
        || word.charAt(0) == 'u') {
      return word;
      // return the word
    }
    // else 

    // Get the first letter
    char firstLetter = word.charAt(0);
    // Remove firstLetter from the word

    word = word.substring(1);
    // Move firstLetterr to the end
    word = word + firstLetter; 

    // Add ay to the end of the string
    return word + "ay";
  }

    // Method to help with testing, you do not need to read this.
    public static void assertEqual(int testNumber, String actual, String expected) {
        if (!expected.equals(actual)) {
        System.out.println("Test " + testNumber + " failed! Expected: '" + expected + "', but got: '" + actual + "'");
        } else {
        System.out.println("Test " + testNumber + " passed!");
        }
    }
    }
  
  