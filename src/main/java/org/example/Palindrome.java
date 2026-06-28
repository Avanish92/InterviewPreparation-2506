package org.example;

public class Palindrome {
    public static boolean isPlaindrome(String str){
        if(str.length()<=1){
            return true;
        }
        int left=0;
        int right=str.length()-1;
       while(left<right) {
           if (str.charAt(left) != str.charAt(right)) {
               return false;
           }
           left++;
           right--;
       }
        return true;
    }
    public static void main(String[] args) {
        String st="dad";
        if(isPlaindrome(st)){
            System.out.println("Plaindrome");
        }else{
            System.out.println("Not a Plaindrome");
        }

    }
}
