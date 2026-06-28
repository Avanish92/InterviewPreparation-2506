package org.example;

public class ReverseSentence {
    public static  String RevSentece(String str){
        String[] words =str.split("\\s+");
        String rev="";
        for(int i=words.length-1;i>=0;i--){
            rev+=words[i]+" ";
        }
        return rev;
    }
    public static void main(String[] args) {
      String st = "I Love Java";
      String res = RevSentece(st);
        System.out.println(res);
    }
}
