package w7;

import java.io.*;
import java.util.*;

public class b1 {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        int a = A.length();
        boolean flag = true;
        for(int i = 0; i < a/2; i++){
            char c = A.charAt(i); 
            char k = A.charAt(a-1-i);
            if(c!=k){
                flag = false;
                break;
            }
        }
        if(flag){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
        
        
    }
}


