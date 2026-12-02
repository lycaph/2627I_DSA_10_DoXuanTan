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
public class CODE1 {


    class Result {
        static class Edge {
            int target;
            int weight;

            Edge(int target, int weight) {
                this.target = target;
                this.weight = weight;
            }
        }

        static class Node implements Comparable<Node> {
            int vertex;
            long distance;

            Node(int vertex, long distance) {
                this.vertex = vertex;
                this.distance = distance;
            }

            @Override
            public int compareTo(Node other) {
                return Long.compare(this.distance, other.distance);
            }
        }
        /*
         * Complete the 'shortestReach' function below.
         *
         * The function is expected to return an INTEGER_ARRAY.
         * The function accepts following parameters:
         *  1. INTEGER n
         *  2. 2D_INTEGER_ARRAY edges
         *  3. INTEGER s
         */

        public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
            // Write your code here
            List<List<Edge>> graph = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                graph.add(new ArrayList<>());
            }

            for (List<Integer> edge : edges) {
                int u = edge.get(0);
                int v = edge.get(1);
                int w = edge.get(2);
                graph.get(u).add(new Edge(v, w));
                graph.get(v).add(new Edge(u, w));
            }

            long[] dist = new long[n + 1];
            Arrays.fill(dist, Long.MAX_VALUE);
            dist[s] = 0;

            PriorityQueue<Node> pq = new PriorityQueue<>();
            pq.offer(new Node(s, 0L));

            while (!pq.isEmpty()) {
                Node current = pq.poll();
                int u = current.vertex;

                if (current.distance > dist[u]) {
                    continue;
                }

                for (Edge edge : graph.get(u)) {
                    int v = edge.target;
                    long newDist = dist[u] + edge.weight;
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        pq.offer(new Node(v, newDist));
                    }
                }
            }

            List<Integer> ans = new ArrayList<>(Math.max(0, n - 1));
            for (int i = 1; i <= n; i++) {
                if (i == s) {
                    continue;
                }
                ans.add(dist[i] == Long.MAX_VALUE ? -1 : (int) dist[i]);
            }

            return ans;
        }

    }
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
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

                int s = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> result = Result.shortestReach(n, edges, s);

                bufferedWriter.write(
                        result.stream()
                                .map(Object::toString)
                                .collect(joining(" "))
                                + "\n"
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}
