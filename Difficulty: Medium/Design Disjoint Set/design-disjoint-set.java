class MyDSU {
    // define your DSU
    int parent[];
    public MyDSU(int n) {
        // code here
        parent=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;;
        }
    }

    public int find(int x) {
        if(x==parent[x])    return x;
        return find(parent[x]);
        // code here
    }


    public void unionSet(int x, int y) {
        // code here
        int rootx=find(x);
        int rooty=find(y);
        if(rootx!=rooty)    parent[rootx]=y;
    }
};