public class Sponge {

  /*
   * Create a method "spongeCase" that takes a string consisting of one or more words 
   * separated by spaces. It should return a new string converted to "sponge 
   * case," where each word starts with a lowercase letter, and then alternates 
   * between upper and lower case for each following letter in the word.
   *
   * Examples:
   *
   * spongeCase("spongebob")  should return "sPoNgEbOb"
   * spongeCase("Who are YOU calling A Pinhead")  should return "wHo aRe yOu cAlLiNg a pInHeAd"
   * spongeCase("WHAT is UP my dude")  should return "wHaT iS uP mY dUdE"
   * spongeCase("debí tirar más fotos") should return dEbÍ tIrAr mÁs fOtOs" (note the accents)
   * spongeCase("E")  should return "e"
   * spongeCase("e")  should return "e"
   * 
   * Hints:
   * There exist the following methods in java:
   * Character.toUpperCase() (e.g. Character.toUpperCase('f'))
   * Character.toLowerCase() (e.g. Character.toLowerCase('Q'))
   * .toCharArray() String method (e.g. myString.toCharArray())
   */


  public static void main(String[] args) {
    // Test cases
    assertEqual(1, spongeCase("spongebob"), "sPoNgEbOb");
    assertEqual(2, spongeCase("Who are YOU calling A Pinhead"), "wHo aRe yOu cAlLiNg a pInHeAd");
    assertEqual(3, spongeCase("WHAT is UP my dude"), "wHaT iS uP mY dUdE");
    assertEqual(4, spongeCase("debí tirar más fotos"), "dEbÍ tIrAr mÁs fOtOs");
    assertEqual(5, spongeCase("E"), "e");
    assertEqual(6, spongeCase("e"), "e");
  }

  /*Notes to self:
  *method named spongeCase that takes in a string of one or more words separated by spaces
  *It should return a new string converted to "sponge case"
  *"sponge case" means each word starts with a lowercase letter,  and then alternates between upper and *lower case for each of the following letters in the word
  */

  /*Pseudo code:
  * Hints:
  * There exist the following methods in java:
  * Character.toUpperCase() (e.g. Character.toUpperCase('f'))
  * Character.toLowerCase() (e.g. Character.toLowerCase('Q'))
  * .toCharArray() String method (e.g. myString.toCharArray())
  * 
  * Steps:
  * 1. Seperate the string in to words by splitting the string at the spaces
  * 2. For each word, we'll loop through the characters in the word then change the case of the character based on whether it's in an even or odd position
  * 2 cont. Capitals will be odd and lowercase will be even (word starts out as a lowercase and alternates after that)
  * 3. After each alteration, the altered letter will be added to a String, and that final string will be returned (after every full iteration through a word, it will add a space)
  */
  // Implement your solution here!
  public static String spongeCase(String sentence) {
    //Step 1: Split the string into words
    String sponge = "";
    String[] words = sentence.split(" ");

    //Step 2: Loop through each word and change the case of the characters
    for (String word : words) {
        
        char[] charArray = word.toCharArray();

        for (int i = 0; i < word.length(); i++) {
            
            //check if character is even
            if (i % 2 == 0) {
                char even = Character.toLowerCase(charArray[i]);
                sponge += even;
            } else {
                //if the character isn't even, it's odd!
                char odd = Character.toUpperCase(charArray[i]);
                sponge += odd; 
            }
        }
        //Add a space at the end of each word (simplest fix I could think for appending a space)
        sponge += " ";
    }
    //Removes the final space added to the last iteration
    return sponge.trim();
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