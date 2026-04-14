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
            /*
            *make an array of words out of the string of sentence
            *result +=
            *for each word in words
            *char[] for each word
            *check if that character is a vowel
            *helper method isVowel
            *
            */
        String[] words = sentence.split(" ");

        String result = "";

        for (String word : words) {

            boolean notVowel = false;
            char old = word.charAt(0);

            for(int i = 0; i < word.length(); i++) {
                char[] charArray = word.toCharArray();
                // char[] newString;

                if (isVowel(word.charAt(0))) {
                    //if (isVowel)() , if charArray[i], isvowel
                    result += charArray[i];
                } else {

                    if (i != 0) {
                        result += charArray[i];
                    }
                    notVowel = true;
                }

                if (i == (word.length() - 1)) {
                    if(notVowel) {
                        result+=old;
                        result+="ay";
                    }
                }
        }
      
        result += " ";
        }
        return result.trim();
    }

    public static boolean isVowel(char letter) {
        //if character is a vowel (a, e, i, o, u)
        if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o'|| letter == 'u') {
            return true;
        }


        return false;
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
  
  