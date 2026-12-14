import java.util.Stack;

public class stock_span_901 {
    static Stack<int[]> st=new Stack<>();
    static int stock(int r){
        int sp=1;
        while(!st.isEmpty() && st.peek()[0]<=r){
            sp=sp+st.peek()[1];
            st.pop();
        }
        st.push(new int[]{r,sp});
        return sp;
    }
    public static void main(String args[]){
        int pr[] = {100, 80, 60, 70, 60, 75, 85};
        int ar[]=new int[pr.length];
        for(int i=0;i<pr.length;i++){
            ar[i]=stock(pr[i]);
            System.out.println(ar[i]);
        }
    }
}
