import java.util.*;
public class contains_dup_III_220
 {
    public static void main(String args[]){
        int ar[]={1,5,9,13};
        int vd=3,id=2;
        boolean x=false;
        TreeSet<Long> ts=new TreeSet<>();
        for(int i=0;i<ar.length;i++){
            if(i>id)
                ts.remove((long)ar[i-id-1]);

            long curr=ar[i];
            Long candi=ts.ceiling(curr);
            if(candi!=null && candi-curr<=vd)
                x=true;

            candi=ts.floor(curr);
            if(candi!=null && curr-candi<=vd)
                x=true;

            ts.add(curr);
        }
System.out.println(x);
    }
}
