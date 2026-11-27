import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int a = 0;
        while(N >= 0){
            if(N % 5 == 0){
                a += N / 5;
                break;
            }
            N -= 3;
            a++;
        }
        System.out.println(N >= 0? a : -1);
    }
}
