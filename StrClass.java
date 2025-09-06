import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class StrClass {
    public static HashMap<Character, Integer> findDup(String str1){
        char[] str = str1.toCharArray();
        HashMap<Character, Integer> result = new HashMap();
        for(int i = 0; i < str.length; ++i){
            int count = 1;
            if(!result.containsKey(str[i])) {
                for (int j = i + 1; j < str.length; ++j) {
                    if (str[i] == str[j]) {
                        ++count;
                    }
                }
            }
            if(count > 1){
                result.put(str[i], count);
            }
        }
        return result;
    }

    public static boolean isRotate(String s1, String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        String str = s1+s1;
        String nStr = subStr(str, 0, str.length(), s2);
        System.out.println(nStr);
        if(nStr.equals(s2)){
            return true;
        }
        return false;
    }

    public static String subStr(String str, int start, int end, String s1){
    if(start-end==-1 || start==end){
        return "";
    }                                                              //avajava"j-a-v-a-a-v-a'j-a-v-a-a-v-a   //avajava'avajava=javaava
        String j = "";
        for(int i = start; i < end; ++i){
            j=j.concat(Character.toString(str.charAt(i)));
            System.out.println(j + " - " + " start " + start + " end  " + end);
            if(j.equals(s1)){
                return s1;
            }
        }
        String newStr1 = subStr(str, start+1, end, s1);
        return newStr1;
    }

    public static boolean isAnagram(String str1, String str2){
        if(str1.length()!=str2.length()){
            return false;
        }
        int start = 0;
        int last = str2.length()-1;
        while (start < str1.length() && last >= 0){
            if(str1.charAt(start)!=str2.charAt(last)){
                return false;
            }
            ++start;
            --last;
        }
        return true;
    }

    public static String reverseStr(String str){
        String[] str1 = str.split(" ");     //my name is khan
        String newStr = "";
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < str1.length; ++i){
            char[] chr = str1[i].toCharArray();
            for(int j = 0; j < chr.length; ++j) {
            stack.push(chr[j]);
            }
            while (!stack.isEmpty()){
                newStr= newStr.concat(stack.pop().toString());
            }
            newStr= newStr.concat(" ");
        }
        return newStr;
    }

    public static void findPercentage(String str){
        int upperCase = 0;
        int lowerCase = 0;
        int digit = 0;
        int other = 0;
        int n = str.length();
        for(int i = 0; i < str.length(); ++i){
            char a = str.charAt(i);
            if(Character.isUpperCase(a)){
                ++upperCase;
            }
            if(Character.isLowerCase(a)){
                ++lowerCase;
            }
            if(Character.isDigit(a)){
                ++digit;
            }
            else {
                ++other;
            }
        }
        DecimalFormat format = new DecimalFormat("##.##");
        System.out.println("Total number of upper case: " + format.format(upperCase*100/n) + " %");
        System.out.println("Total number of lower case: " + format.format(lowerCase*100/n) + " %");
        System.out.println("Total number of digit: " + format.format(digit*100/n) + " %");
        System.out.println("Total number of other: " + format.format(other*100/n) + " %");
    }

    public static void isPos(Object s1, Object s2){
        if(s1==s2){
            System.out.println("The strings work");
        }
        s1 = s1+"ok";
        if(s1==s2){
            System.out.println("The strings work");
        }
        else {
            System.out.println("The strings not similar");
        }
    }

    public static String reverseGap(String input){   //"The cloud networking is Amazon 8 !";  !8n ozamA siginkrowt en doulce h T
        char[] inputArray = input.toCharArray();
        char[] result = new char[inputArray.length];

        for (int i = 0; i < inputArray.length; i++) {
            if (inputArray[i] == ' ') {
                result[i] = ' ';
            }
        }

        int j = result.length - 1;

        for (int i = 0; i < inputArray.length; i++) {    //The World-(T,h,e,' ',W,o,r,l,d)   {d, l, r, ' ', o, W, e, h, T}
            if (inputArray[i] != ' ') {                //
                if (result[j] == ' ') {
                    j--;
                }
                result[j] = inputArray[i];
                j--;
            }
        }
    String newStr=String.valueOf(result);
    return newStr;
    }

    public static String capitalize(String str){
        String[] s1 = str.split(" ");
        String newStr = "";
        for(int i = 0; i < s1.length; ++i){
            String s2 = s1[i];
            for(int j = 0; j < s2.length(); ++j) {
                if (j == 0) {
                    char a = Character.toUpperCase(s2.charAt(j));
                    newStr += a;
                } else {
                    newStr += s2.charAt(j);
                }
            }
            newStr+=' ';
        }
        return newStr;
    }

    public static void main(String[] args){
    String str = "The cloud networking is Amazon 8 !";
    /*char[] chr = str.toCharArray();
    HashMap<Character, Integer> r = findDup(str);
    for(int i = 0; i < chr.length; ++i){
            if (r.containsKey(chr[i])) {
                System.out.println("The character is:" + str.charAt(i)+ " " + r.get(chr[i]));
            }
        }*/
        //String result = reverseStr(str);
        //System.out.print(result);
        //System.out.print(isRotate("avajava","javaava"));
        //System.out.println(isAnagram("keep", "peek"));
        //isPos("Java is Java","Java is Java");
        //System.out.println(reverseGap(str));
        //findPercentage("Hello !");
        System.out.println(capitalize(str));
    }
}
