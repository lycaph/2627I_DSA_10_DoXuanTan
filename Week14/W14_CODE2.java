import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class W14_CODE2 {
    class Result {

        /*
         * Complete the 'prims' function below.
         *
         * The function is expected to return an INTEGER.
         * The function accepts following parameters:
         *  1. INTEGER n
         *  2. 2D_INTEGER_ARRAY edges
         *  3. INTEGER start
         */

        private static class Edge {
            int to;
            int weight;

            Edge(int to, int weight) {
                this.to = to;
                this.weight = weight;
            }
        }
        public static int prims(int n, List<List<Integer>> edges, int start) {
            List<List<Edge>> adj = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            for (List<Integer> e : edges) {
                int u = e.get(0);
                int v = e.get(1);
                int w = e.get(2);
                adj.get(u).add(new Edge(v, w));
                adj.get(v).add(new Edge(u, w));
            }

            boolean[] visited = new boolean[n + 1];
            PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(edge -> edge.weight));

            visited[start] = true;
            pq.addAll(adj.get(start));

            int totalWeight = 0;
            int visitedCount = 1;

            while (!pq.isEmpty() && visitedCount < n) {
                Edge current = pq.poll();
                if (visited[current.to]) {
                    continue;
                }

                visited[current.to] = true;
                totalWeight += current.weight;
                visitedCount++;

                for (Edge next : adj.get(current.to)) {
                    if (!visited[next.to]) {
                        pq.offer(next);
                    }
                }
            }

            return totalWeight;
        }
    }

        public static void main(String[] args) throws IOException {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

            String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

            int n = Integer.parseInt(firstMultipleInput[0]);

            int m = Integer.parseInt(firstMultipleInput[1]);

            List<List<Integer>> edges = new ArrayList<>();

            IntStream.range(0, m).forEach(i -> {
                try {
                    edges.add(
                            Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                    .map(Integer::parseInt)
                                    .collect(toList())
                    );
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            });

            int start = Integer.parseInt(bufferedReader.readLine().trim());

            int result = Result.prims(n, edges, start);

            bufferedWriter.write(String.valueOf(result));
            bufferedWriter.newLine();

            bufferedReader.close();
            bufferedWriter.close();
        }

}
