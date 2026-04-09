import java.util.*;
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
        // (a, e, i, o, or u)
        char[] cs = {'a', 'e', 'i', 'o', 'u'};
        if(sentence.indexOf(" ")>1){//TO FINISH
            String s1 = sentence;
            List<String> s2Strings = new ArrayList<>();
            while(s1.indexOf(" ")>=1){
                int sn = s1.indexOf(" ");
                s2Strings.add(s1.substring(0, sn));
                s1 = s1.substring(sn+1);
            }
            s2Strings.add(s1);
            for(int i = 0; i < s2Strings.size(); i++){
                if(!csHas(s2Strings.get(i).charAt(0), cs)){//if cs contains chat at 0
                    s2Strings.set(i, s2Strings.get(i).substring(1) + s2Strings.get(i).charAt(0) + "ay");
                }
            }
            String r = "";
            for(String s : s2Strings){
                if(!(r=="")){
                    r=r+" "+s;
                }
                else r = s;
            }
            return r;
        }
        else{//DONE
            if(csHas(sentence.charAt(0), cs)){//if cs contains chat at 0
                return sentence;
            }
            return sentence.substring(1) + sentence.charAt(0) + "ay";
        }
    }

    public static boolean csHas(char c, char[] cs){
        for(char x : cs){
            if(x==c) return true;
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
  
  