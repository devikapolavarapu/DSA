class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        if (pairs.isEmpty()) {
            return s;
        }

        int n = s.length();
        int[] parents = new int[n];
        int[] sizes = new int[n];

        for (int i = 0; i < n; i++) {
            parents[i] = i;
            sizes[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            this.unite(parents, sizes, pair.getFirst(), pair.getLast());
        }

        int[] firstIndexInComponent = new int[n];
        int[] nextIndexInComponent = new int[n];
        int[] firstIndexByLetter = new int[26];
        int[] nextIndexByLetter = new int[n];

        char[] result = s.toCharArray();

        for (int i = n - 1; i >= 0; i--) {
            int parent = this.parentOf(parents, i);
            if (sizes[parent] == 1) {
                continue;
            }

            nextIndexInComponent[i] = firstIndexInComponent[parent];
            firstIndexInComponent[parent] = i + 1;

            int letter = result[i] - 'a';
            nextIndexByLetter[i] = firstIndexByLetter[letter];
            firstIndexByLetter[letter] = i + 1;
        }

        for (int letter = 0; letter < 26; letter++) {
            int index = firstIndexByLetter[letter];

            while (index-- != 0) {
                int parent = parents[index];
                int target = firstIndexInComponent[parent] - 1;

                result[target] = (char) ('a' + letter);
                firstIndexInComponent[parent] = nextIndexInComponent[target];
                index = nextIndexByLetter[index];
            }
        }

        return new String(result);
    }

    private void unite(int[] parents, int[] sizes, int x, int y) {
        int rootX = this.parentOf(parents, x);
        int rootY = this.parentOf(parents, y);

        if (rootX == rootY) {
            return;
        }

        if (sizes[rootX] < sizes[rootY]) {
            parents[rootX] = rootY;
            sizes[rootY] += sizes[rootX];
        } else {
            parents[rootY] = rootX;
            sizes[rootX] += sizes[rootY];
        }
    }

    private int parentOf(int[] parents, int x) {
        if (parents[x] == x) {
            return x;
        }
        return parents[x] = this.parentOf(parents, parents[x]);
    }
}