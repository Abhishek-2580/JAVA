public class A3 {
    public static void main(String []args){
        int arr[]={5,3,4,2,1};
        int n=arr.length;
        System.out.println("Before swap");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        for(int i=1;i<n;i++){
            int key =arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        System.out.println("After swap:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
