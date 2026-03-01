import java.util.Arrays;
public class BubbleSort{
    public static void main(String[] args){
        int a[]={6,8,9,3,4,11,10};
        for(int i=0;i<a.length-1;i++){
            for(int j=0;j<a.length-i;j++){
                if(a[j-1]>a[j]){
                    int temp=a[j-1];
                    a[j-1]=a[j];
                    a[j]=temp;
                }
            }
        }
        System.out.println(Array.toString[a]);
    }
}