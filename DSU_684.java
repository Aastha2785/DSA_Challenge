// the question redundant conenctions in leetcode should be done by this way 

public class DSU_684 {
    static int find(int a,int parent[]){
        if(a==parent[a])
            return a;
        return find(parent[a],parent);
    }
    static void union(int a, int b, int parent[]){
        int ra=find(a,parent);
        int rb=find(b,parent);
        if(ra!=rb){
            parent[rb]=ra;
        }
    }
    public static void main(String args[]){
        int[][]edges = {
    {1, 2},
    {2, 3},
    {1, 3},
    {3, 4},
    {4, 5}
};
int parent[]=new int[edges.length+1];
for(int i=0;i<edges.length+1;i++){
    parent[i]=i;
}
for(int i[]:edges){
    int x=i[0];
    int y=i[1];
    if(find(x,parent)==find(y,parent)){
        System.out.println(x+","+y);
        break;
    }
    else{
        union(x,y,parent);
    }
}
    }
}
