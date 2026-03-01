public class Anagrams{
    public static void main(String[]args){
        String s1="silent",s2="enlist";
        if(s1.length()==s2.length()){
            char ch1[]=s1.toUpperCase().toCharArray();
            char ch2[]=s2.toUpperCase().toCharArray();
            Sort(ch1);
            Sort(ch2);
            String s3=new String(ch1);
            String s4=new String(ch2);
            if(s3.equals(s4))
            System.out.println("Anagrams");
        }
    }
    public static void Sort(char ch[]){
        for(int i=0;i<ch.length;i++){
        for(int j=1;j<ch.length;j++){
            if(ch[j-1]>ch[j]){
                char temp=ch[j-1];
                ch[j-1]=ch[j];
                ch[j]=temp;
            }
         }
        }
    }
}