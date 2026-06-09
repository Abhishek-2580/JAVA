public class A2 {
    public static void main(String []args){
        int arr[]={5,4,3,2,1};
        int n=arr.length;
        System.out.println("Before swap");
        for(int i=0;i<n;i++){
            System.out.print(" "+arr[i]);
        }
        for(int i=n;i>0;i--){
            for(int j=0;j<i-1;j++){
                if(arr[j]>arr[j+1]){
                    int tem=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=tem;
                }
            }
        }
         System.out.print(" \n");
        for(int i=0;i<n;i++){
         System.out.print(" "+arr[i]);
        }
        

    }
}
