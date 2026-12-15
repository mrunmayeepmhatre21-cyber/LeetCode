
class Solution {
    List<Integer>[] graph;
    int[] visited;
    List<Integer> ans;

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        graph = new ArrayList[numCourses];
        visited = new int[numCourses];
        ans = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] p : prerequisites) {
            graph[p[1]].add(p[0]);
        }

        for (int i = 0; i < numCourses; i++) {
            if (visited[i] == 0) {
                if (!dfs(i)) {
                    return new int[0];
                }
            }
        }

        Collections.reverse(ans);

        return ans.stream()
                   .mapToInt(Integer::intValue)
                   .toArray();
    }

    boolean dfs(int node) {

        if (visited[node] == 1) return false;

        if (visited[node] == 2) return true;

        visited[node] = 1;

        for (int neighbour : graph[node]) {
            if (!dfs(neighbour)) {
                return false;
            }
        }

        visited[node] = 2;
        ans.add(node);

        return true;
    }
}
