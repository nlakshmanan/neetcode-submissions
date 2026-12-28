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

    /*
    ✅ Your find() as written will return the correct root

    Even though it’s “weird”, it’s still walking upward and stops only when it hits a node whose parent is itself (a root). Since in a valid DSU there’s exactly one root per tree, you’ll still end up at the root.

    So correctness-wise, it generally works.

    So what’s the real issue then?

    Not “it returns a wrong root”, but:

    1) It’s not actually doing path compression / halving

    Path halving is supposed to update pointers along the path to make future finds faster.

    In path halving, the key idea is:

    at node x, set parent[x] = parent[parent[x]]

    then move x = parent[x]

    Your code does:

    set parent = parent[parent]

    but never updates map for any node you traversed (including x)

    So it’s basically just a jumping walk, not compression.

    That means:

    It can still be close to O(height) each time (height can be big without union-by-rank/size, or if rank isn’t maintained perfectly).

    You don’t get the nice amortized almost O(1) behavior DSU is famous for.

        public int find(int x) {
        //return parent of n;
        int parent = map.get(x);
        while(map.get(parent) != parent) {
            parent = map.get(map.get(parent)); //get the grandparent;
        }

        return parent;
    }
    */
    public int find(int x) {
        while (map.get(x) != x) {
            int parent_x = map.get(x);
            map.put(parent_x, map.get(map.get(parent_x))); //path compression
            x = map.get(parent_x);
        }
        return x;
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
