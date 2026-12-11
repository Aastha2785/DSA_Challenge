// this question is locked in leetcode but this solution gives correct output 

import java.util.HashSet;

public class connect_comp_323 {
    static int find(int a,int p[]){
        if(a==p[a]){
            return a;
        }
        return find(p[a],p);
    }
    static void merge(int a,int b,int p[]){
        int ra=find(a,p);
        int rb=find(b,p);
        if(ra!=rb){
            p[rb]=ra;
        }
    }
    public static void main(String args[]){
        int n = 7;

int [][]edges = {
    {0,1},
    {1,2},
    {3,4},
    {5,6}
};
int p[]=new int[n];
for(int i=0;i<7;i++){
    p[i]=i;
}

for(int i[]:edges){
    int x=i[0];
    int y=i[1];
    merge(x,y,p);
}
HashSet<Integer> hs=new HashSet<>();
for(int i:p){
    hs.add(i);
}
System.out.println(hs.size());
    }
}
