import java.util.ArrayList;

public class course_210 {
    
    static int[] cour(int nc,int[][]pre){
        ArrayList<ArrayList<Integer>> ar=new ArrayList<>();
        
        for(int i=0;i<nc;i++){
            ar.add(new ArrayList<>());
        }
        ArrayList<Integer> xi=new ArrayList<>();
        for(int i=0;i<pre.length;i++){
            int a=pre[i][0];
            int b=pre[i][1];
            ar.get(b).add(a);
        }
        int vsi[]=new int[nc];
        for(int i=0;i<nc;i++){
        if(dfs(ar,vsi,i,xi))
            return new int[]{};
    }
    int y[]=new int[nc];
    int j=0;
    for(int i:xi){
        y[j]=i;
        j++;
    }
    return y;
    }
    static boolean dfs(ArrayList<ArrayList<Integer>> ar, int vsi[],int st,ArrayList<Integer> xi){
        if(vsi[st]==1)
            return true;
        if(vsi[st]==2)
            return false;

        vsi[st]=1;

        for(int x:ar.get(st)){
            if(vsi[st]==0){
            if(dfs(ar,vsi,x,xi))
                return true;
        }
        }
        xi.add(st);
        vsi[st]=2;
        return false;
    }
    public static void main(String args[]){
        int nc = 4;

int[][] pre = {
    {1, 0},
    {2, 0},
    {3, 1},
    {3, 2},
    {0, 3}
};
int p[]=cour(nc,pre);
for(int i=0;i<p.length;i++)
System.out.println(p[i]+" ");
    }
}
