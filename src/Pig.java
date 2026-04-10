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
        // deconstruct string into array
        String[] sentenceArr = sentence.split(" ");
        // empty return string
        String pigSentence = "";
        // null string for new words
        String pigWord;
        for (int p = 0; p < sentenceArr.length; p++) {

            // if vowel
            if (sentenceArr[p].charAt(0) == 'a' ||
            sentenceArr[p].charAt(0) == 'e' ||
            sentenceArr[p].charAt(0) == 'i' ||
            sentenceArr[p].charAt(0) == 'o' ||
            sentenceArr[p].charAt(0) == 'u') {
                // do nothing
            } 
            
            // if not vowel
            else {
                pigWord = "";

                // create new word without first letter
                for (int i = 1; i < sentenceArr[p].length(); i++) { pigWord += sentenceArr[p].charAt(i); }
                // add first letter and "ay" to the end
                pigWord += sentenceArr[p].charAt(0) + "ay";
                // reassign with new word
                sentenceArr[p] = pigWord;
            }

            // does not add space at the end if it's the last word
            if (p != sentenceArr.length - 1) { sentenceArr[p] += " "; }
        }

        // rebuild string for return
        for (String word : sentenceArr) { pigSentence += word; }
        return pigSentence;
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
  
  