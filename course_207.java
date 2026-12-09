import java.util.ArrayList;

public class course_207 {
    static boolean cour(int nc,int[][]pre){
        ArrayList<ArrayList<Integer>> ar=new ArrayList<>();
        for(int i=0;i<nc;i++){
            ar.add(new ArrayList<>());
        }
        for(int i=0;i<pre.length;i++){
            int a=pre[i][0];
            int b=pre[i][1];
            ar.get(b).add(a);
        }
        int vsi[]=new int[nc];
        for(int i=0;i<nc;i++){
        if(dfs(ar,vsi,i))
            return false;
    }
    return true;
    }
    static boolean dfs(ArrayList<ArrayList<Integer>> ar, int vsi[],int st){
        if(vsi[st]==1)
            return true;
        if(vsi[st]==2)
            return false;

        vsi[st]=1;

        for(int x:ar.get(st)){
            if(dfs(ar,vsi,x))
                return true;
        }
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
boolean x=cour(nc,pre);
System.out.println(x);
    }
}
