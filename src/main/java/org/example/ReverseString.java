package org.example;

public class ReverseString {
    public static  String ReverseStr(String str){
        if(str==null || str.length()<=1){
            return str;
        }
        return ReverseStr(str.substring(1))+str.charAt(0);
    }
    public static void main(String[] args) {
        String str="Automation";
        String res = ReverseStr(str);
        System.out.print(res);
    }
}
