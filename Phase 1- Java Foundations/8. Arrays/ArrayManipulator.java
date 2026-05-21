public class ArrayManipulator{
    static int[] reverse(int a[]){
        for(int i=0;i<a.length/2;i++){
            int temp=a[i];
            a[i]=a[a.length-1-i];
            a[a.length-1-i]=temp;
        }return a;
    }
    static int count(int a[],int n){
       int count=0;
       for(int i=0;i<a.length;i++){
        if(a[i]>n){
            count++;
        }
       }return count;
    }
    static int[] remNeg(int a[]){
        int b[]=new int[a.length];
        int j=0;
        for(int i=0;i<a.length;i++){
            if(a[i]>=0){
                b[j]=a[i];
                j++;
            }
            }return b;
    }
    public static void main(String[] args){
        int a[]={3,-1,4,1,5,-9,2,6};
        int n=3;
        System.out.println("the reversed array is " );
        a=reverse(a);
        for(int i=0;i<a.length;i++){
            System.out.print((a[i]) + " ");
        }
        System.out.println();
        System.out.println("the number of elements greater than 3 is " + count(a,n));
        System.out.println("the new array with all negative numbers removed is ");
        a=remNeg(a);
        for(int i=0;i<a.length;i++){
            System.out.print(a[i] + " ");
        }
    }
}
