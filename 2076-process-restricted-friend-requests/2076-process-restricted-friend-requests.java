class Solution { 
   Set<Integer>[] rSet;  
   Set<Integer>[] fSet; 
   int[] location;
   public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
       rSet = new Set[n];  
       fSet = new Set[n];
       location = new int[n]; 
       boolean[] ans = new boolean[requests.length]; 
       
       for(int i = 0; i<n; i++) { 
           location[i] = i; 
           rSet[i] = new HashSet<>();  
           fSet[i] = new HashSet<>(); 
           fSet[i].add(i); 
           
       }   
       
       for(int[] restriction: restrictions) { 
           int a = restriction[0];
           int b = restriction[1]; 
           rSet[a].add(b); 
           rSet[b].add(a);
       }  
        
       for(int i = 0; i<requests.length; i++) {  
           int a = requests[i][0] ;
           int b = requests[i][1];
           ans[i] = union(a,b);
       } 
       
       return ans;
   } 
   public boolean union(Integer f1, Integer f2) { 
       int f1Head = find(f1); 
       int f2Head = find(f2); 
       if(f1Head == f2Head) return true; 
        
       int u1, u2; 
       Set<Integer> f1Friends = fSet[f1Head]; 
       Set<Integer> f2Friends = fSet[f2Head];
       if(f1Friends.size()>f2Friends.size()) { 
           u1 = f1Head; 
           u2 = f2Head;
       } 
       else { 
           u1 = f2Head; 
           u2 = f1Head;
       } 
       for(Integer friend : fSet[u2]) { 
           if(rSet[u1].contains(friend)) return false;
       } 
       
       fSet[u1].addAll(fSet[u2]); 
       rSet[u1].addAll(rSet[u2]);  
       location[u2] = u1;
       
       fSet[u2] = null; 
       rSet[u2] = null; 
       return true;
   } 
   public int find(int head) { 
       return location[head] == head ? head : (location[head] = find(location[head]));
   }
}