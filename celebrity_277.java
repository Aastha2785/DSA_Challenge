public class celebrity_277 {
    public static void main(String args[]){
        int ar[][]={
        {0, 1, 1},
        {0, 0, 1},
        {0, 0, 0}
    };
    int x=-1;

    for(int j=0;j<ar[0].length;j++){
        x=-1;
        for(int i=0;i<ar.length;i++){
            if(i!=j){
                if(ar[i][j]==0){
                    x=0;
                    break;
                }
            }
        }
        if(x==-1){
            System.out.println("Found celebrity "+j);
            break;
        }

    }
    if(x==0)
        System.out.println(" No celebrity found");
    }
}
