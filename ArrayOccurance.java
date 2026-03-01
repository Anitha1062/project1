public class Occurance{
    public static void main(String[]args){
        int a[]={2,3,4,5,6,7,9,};
        int visit[]=new int[a.length];
        for(int i=0;i<a.length;i++){
            int c=0;
            if(visit[i]!=1){
     for(int j=i+1;j<a.length;j++){
        if(a[i]==a[j]){
        c++;
        visit[j]=1;
        }
        
     }
     System.out.println(a[i]+""+c);
            }
        }
    }
}