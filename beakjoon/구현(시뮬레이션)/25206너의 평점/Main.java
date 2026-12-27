import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<String[]> list = new ArrayList<>();
        for(int i=0; i<20; i++) {
            String input = br.readLine();
            String[] split = input.split(" ");
            list.add(split);
        }

        double result = 0d;
        double div = 0d;
        for(int i=0; i<20; i++) {
            String score = list.get(i)[2];
            double s = Double.parseDouble(list.get(i)[1]);
            switch (score) {
                case "A+" : result+=(4.5*s); break;
                case "A0" : result+=(4.0*s); break;
                case "B+" : result+=(3.5*s); break;
                case "B0" : result+=(3.0*s); break;
                case "C+" : result+=2.5*s; break;
                case "C0" : result+=2.0*s; break;
                case "D+" : result+=1.5*s; break;
                case "D0" : result+=1.0*s; break;
                case "F" : result+=0.0; break;
            }
            if(score.equals("P")) continue;
            div+=s;
        }

        System.out.printf("%.6f",result/div);
    }
}
