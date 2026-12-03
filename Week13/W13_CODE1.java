import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class W13_CODE1 {
    class Result {

        /*
         * Complete the 'connectedCell' function below.
         *
         * The function is expected to return an INTEGER.
         * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
         */
        private static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
        private static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};

        public static int connectedCell(List<List<Integer>> matrix) {
            // Write your code here
            boolean visited[][] = new boolean[matrix.size()][matrix.get(0).size()];
            int maxRegion = 0;
            for (int r = 0; r<matrix.size();r++) {
                for (int c = 0; c<matrix.get(0).size(); c++) {
                    if (matrix.get(r).get(c) == 1 && !visited[r][c]) {
                        int area = dfs(r, c, matrix.size(), matrix.get(0).size(), matrix, visited);
                        maxRegion = Math.max(maxRegion, area);
                    }
                }
            }
            return maxRegion;
        }

        private static int dfs(int r, int c, int n, int m, List<List<Integer>> matrix, boolean[][] visited) {
            visited[r][c] = true;
            int count = 1;

            for (int i = 0; i < 8; i++) {
                int nr = r + DR[i];
                int nc = c + DC[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m
                        && matrix.get(nr).get(nc) == 1
                        && !visited[nr][nc]) {
                    count += dfs(nr, nc, n, m, matrix, visited);
                }
            }

            return count;
        }

    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.connectedCell(matrix);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

