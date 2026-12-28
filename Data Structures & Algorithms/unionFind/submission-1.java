class UnionFind {

    HashMap<Integer,Integer> map = new HashMap<>(); //map of node to parent
    HashMap<Integer,Integer> rank = new HashMap<>(); //map of node to parent
    int n;
    public UnionFind(int n) {
        this.n = n;
        //Initializing parent of each node is the node itself.
        for (int i = 0; i<n; i++) {
            map.put(i, i);
            rank.put(i,1);
        }
    }

    public int find(int x) {
        //return parent of n;
        int parent = map.get(x);
        while(map.get(parent) != parent) {
            parent = map.get(map.get(parent)); //get the grandparent;
        }

        return parent;
    }

    public boolean isSameComponent(int x, int y) {
        return find(x) == find(y);
    }

    /*
    1.  Rank: Rank is only valid for root nodes, not for arbitrary nodes.
    2. Attach the parent with smaller rank to the tree with bigger rank. 
    3. Remember rank is the height of the tree that is attached to the node. 

    (q1) Why no rank doesn't change when both trees are not equal? 

    In Union by Rank,
    rank ≈ height of the tree (upper bound, not exact after path compression).

    The goal is simple:

    (q2) Always attach the shorter tree under the taller tree
    so height does NOT increase unnecessarily.

    (q3) Rank changes only when trees are of equal height.
    */
    public boolean union(int x, int y) {
        int parent_x = find(x);
        int parent_y = find(y);

        if (parent_x == parent_y) {
            return false;
        }

        int rank_x = rank.get(parent_x);
        int rank_y = rank.get(parent_y);

        if (rank_x < rank_y) {
            
            map.put(parent_x, parent_y);

        } else if (rank_x > rank_y){
            //take the parent of y and make it as child of x
            map.put(parent_y, parent_x);
            //update parent y rank
            
        } else {
            map.put(parent_y, parent_x);
            rank.put(parent_x, rank_x + 1);
        }

        return true;
    }

    public int getNumComponents() {

        Set<Integer> parents = new HashSet<>();
        /*
        This is wrong because.
        Because e.getValue() might be an intermediate parent, not the final root. Example: 3 -> 2 -> 1. Value for 3 is 2, not 1.
        for (Map.Entry<Integer,Integer> e : map.entrySet()) {
            parents.add(e.getValue());
        }*/
        for (int i = 0; i<n; i++) {
            int par  = find(i);
            parents.add(par);
        }
        return parents.size();
    }
}
