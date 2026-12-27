import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static boolean[][] visited;
    static String[] input;
    static int row;
    static int col;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        row = Integer.parseInt(st.nextToken());
        col = Integer.parseInt(st.nextToken());
        input = new String[row];
        visited = new boolean[row][col];

        for (int i = 0; i < row; i++) {
            input[i] = br.readLine();
        }
        int count = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length(); j++) {
                if(!visited[i][j]) {
                    char target = input[i].charAt(j);
                    dfs(i,j,target);
                    count++;
                }
            }
        }
        System.out.println(count);
    }

    static void dfs(int startRow, int startCol, char target) {
        if(visited[startRow][startCol]) return;
        visited[startRow][startCol] = true;

        if(target=='-' && startCol+1<col) {
            char next = input[startRow].charAt(startCol+1);
            if(next=='|') return;
            dfs(startRow,startCol+1,target);
        }else if(target=='|' && startRow+1<row) {
            char next = input[startRow+1].charAt(startCol);
            if(next=='-') return;
            dfs(startRow+1,startCol,target);
        }
    }
}
