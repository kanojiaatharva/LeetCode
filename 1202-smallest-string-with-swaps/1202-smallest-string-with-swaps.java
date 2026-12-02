import java.util.*;

class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        char[] arr = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (visited[i]) {
                continue;
            }

            Queue<Integer> queue = new LinkedList<>();

            List<Integer> indices = new ArrayList<>();
            List<Character> chars = new ArrayList<>();

            queue.add(i);
            visited[i] = true;

            while (!queue.isEmpty()) {

                int curr = queue.poll();

                indices.add(curr);
                chars.add(arr[curr]);

                for (int neighbor : graph.get(curr)) {

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }

            Collections.sort(indices);
            Collections.sort(chars);

            for (int j = 0; j < indices.size(); j++) {
                arr[indices.get(j)] = chars.get(j);
            }
        }

        return new String(arr);
    }
}