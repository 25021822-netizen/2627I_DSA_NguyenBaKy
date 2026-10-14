import java.io.*;
import java.util.*;

public class b3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        int n = sc.nextInt();
        for(int i = 0; i<n;i++){
            int type = sc.nextInt();
            if(type == 1){
                int x = sc.nextInt();
                s1.push(x);
            }
            if(s2.isEmpty()){
                while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            
            }
            if(type == 2){
                s2.pop();
            }
            if(type == 3){
                System.out.println(s2.peek());
            }
        }
    }
}