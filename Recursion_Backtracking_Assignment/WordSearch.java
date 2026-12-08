public class WordSearch {
    static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};

    static boolean exists(char[][] grid, String word) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for (int r = 0; r < grid.length; r++)
            for (int c = 0; c < grid[0].length; c++)
                if (search(grid, word, 0, r, c, visited)) return true;
        return false;
    }

    static boolean search(char[][] grid, String word, int index, int r, int c, boolean[][] visited) {
        if (index == word.length()) return true;
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return false;
        if (visited[r][c] || grid[r][c] != word.charAt(index)) return false;
        visited[r][c] = true;
        for (int d = 0; d < 8; d++)
            if (search(grid, word, index + 1, r + DR[d], c + DC[d], visited)) {
                visited[r][c] = false;
                return true;
            }
        visited[r][c] = false;
        return false;
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'C', 'A', 'T', 'S'},
            {'O', 'R', 'E', 'A'},
            {'D', 'E', 'A', 'M'},
            {'E', 'L', 'L', 'S'}
        };
        String word = args.length == 0 ? "DREAM" : args[0].toUpperCase();
        System.out.println(word + " exists: " + exists(grid, word));
    }
}
