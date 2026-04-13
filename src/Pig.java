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

    /** Turns a sentence into a pig latin version of that string.  
     * 
     * @param sentence The sentence to be turned into pig Latin. Can be one word.
     * 
     * @return The String in pig Latin.
     */
    public static String pigLatin(String sentence) {
        // Track a new sentence as a String
        // For each word in the given sentence
        // If word starts with vowel: add it to the new sentence
        // Else:
        //  1. Cut off the first letter
        //  2. Add that letter to the back of the word
        //  3. Add "ay" to the end of the word

        String newSentence = "";
        for (String word : sentence.split(" ")) {
            // If the word does not start with a vowel
            if (!(word.startsWith("a") || word.startsWith("e") || word.startsWith("i") || word.startsWith("o") || word.startsWith("u"))) {
                // Pig latinfy it (first letter moved to the end and "ay" added to the end)
                char start = word.charAt(0);
                word = word.substring(1);
                word += start+"ay";
            }
            // Add the word to the altered sentence.
            newSentence += " " + word;
        }

        // Strip the leading/ending whitespace
        newSentence = newSentence.strip();
        return newSentence;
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
  
  