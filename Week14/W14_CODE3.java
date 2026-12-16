import java.io.*;
import java.util.*;
import java.util.stream.*;

public class W14_CODE3 {

    class Result {

        private static class Edge implements Comparable<Edge> {
            int u;
            int v;
            int weight;

            Edge(int u, int v, int weight) {
                this.u = u;
                this.v = v;
                this.weight = weight;
            }

            @Override
            public int compareTo(Edge other) {
                return Integer.compare(this.weight, other.weight);
            }
        }

        private static class UnionFind {
            int[] parent;
            int[] rank;

            UnionFind(int n) {
                parent = new int[n + 1];
                rank = new int[n + 1];
                for (int i = 0; i <= n; i++) {
                    parent[i] = i;
                }
            }

            int find(int x) {
                if (parent[x] != x) {
                    parent[x] = find(parent[x]);
                }
                return parent[x];
            }

            boolean union(int a, int b) {
                int rootA = find(a);
                int rootB = find(b);
                if (rootA == rootB) {
                    return false;
                }
                if (rank[rootA] < rank[rootB]) {
                    parent[rootA] = rootB;
                } else if (rank[rootA] > rank[rootB]) {
                    parent[rootB] = rootA;
                } else {
                    parent[rootB] = rootA;
                    rank[rootA]++;
                }
                return true;
            }
        }

        public static int kruskals(int gNodes, List<Integer> gFrom, List<Integer> gTo, List<Integer> gWeight) {
            int edgeCount = gWeight.size();
            List<Edge> edges = new ArrayList<>(edgeCount);
            for (int i = 0; i < edgeCount; i++) {
                edges.add(new Edge(gFrom.get(i), gTo.get(i), gWeight.get(i)));
            }

            Collections.sort(edges);

            UnionFind uf = new UnionFind(gNodes);
            int totalWeight = 0;
            int edgesUsed = 0;

            for (Edge edge : edges) {
                if (uf.union(edge.u, edge.v)) {
                    totalWeight += edge.weight;
                    edgesUsed++;
                    if (edgesUsed == gNodes - 1) {
                        break;
                    }
                }
            }

            return totalWeight;
        }
    }

        public static void main(String[] args) throws IOException {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

            String[] gNodesEdges = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

            int gNodes = Integer.parseInt(gNodesEdges[0]);
            int gEdges = Integer.parseInt(gNodesEdges[1]);

            List<Integer> gFrom = new ArrayList<>();
            List<Integer> gTo = new ArrayList<>();
            List<Integer> gWeight = new ArrayList<>();

            IntStream.range(0, gEdges).forEach(i -> {
                try {
                    String[] gFromToWeight = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                    gFrom.add(Integer.parseInt(gFromToWeight[0]));
                    gTo.add(Integer.parseInt(gFromToWeight[1]));
                    gWeight.add(Integer.parseInt(gFromToWeight[2]));
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            });

            int res = Result.kruskals(gNodes, gFrom, gTo, gWeight);

            bufferedWriter.write(String.valueOf(res));
            bufferedWriter.newLine();

            bufferedReader.close();
            bufferedWriter.close();
        }
}
