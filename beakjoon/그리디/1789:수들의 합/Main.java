import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long input = Long.parseLong(br.readLine());
        long sum = 0l;
        long number  = 1L;
        while(true) {
            sum+=number;
            if(sum>input) {
                number--;
                break;
            };
            number++;
        }
        System.out.println(number);
    }
}
