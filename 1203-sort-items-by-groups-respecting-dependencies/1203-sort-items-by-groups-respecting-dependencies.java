class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int singleElements = 0;
        ArrayList<Integer>[] groups = new ArrayList[m + n];
        for(int i = 0; i < m + n; i++)
            groups[i] = new ArrayList<>();
        int[] inDeg = new int[n];
        int[] groupInDeg = new int[m + n];
        Arrays.fill(groupInDeg, -1);
        for(int i = 0; i < n; i++) {
            if(group[i] == -1)
                group[i] = m + (singleElements++);
            groups[group[i]].add(i);
            groupInDeg[group[i]] = 0;
        }

        ArrayList<Integer>[] map = new ArrayList[n];
        for(int i = 0; i < n; i++)
            map[i] = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            for(Integer j: beforeItems.get(i)) {
                map[j].add(i);
                inDeg[i]++;
                if(group[i] != group[j])
                    groupInDeg[group[i]]++;
            }
        }

        int resI = 0;
        int[] res = new int[n];
        Queue<Integer> gq = new LinkedList<>();
        for(int i = 0; i < m + n; i++) {
            if(groupInDeg[i] == 0)
                gq.add(i);
        }

        while(!gq.isEmpty()) {
            int gi = gq.remove();
            groupInDeg[gi] = -1;
            boolean found = false;
        
            Queue<Integer> q = new LinkedList<>();
            for(int x: groups[gi]) {
                if(inDeg[x] == 0)
                    q.add(x);
            }

            while(!q.isEmpty()) {
                int curr = q.remove();
                res[resI++] = curr;
                for(int neighbor: map[curr]) {
                    inDeg[neighbor]--;
                    if(group[neighbor] == gi && inDeg[neighbor] == 0)
                        q.add(neighbor);
                    else if(group[neighbor] != -1) {
                        if(--groupInDeg[group[neighbor]] == 0)
                            gq.add(group[neighbor]);
                    }
                }
            }
        }
        if(resI != n)
            return new int[0];
        return res;
    }
}