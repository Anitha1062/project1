public class MaxLength{
    public static void main(String[]args){
        String s="java is a programming language";
        String st=s.split("");
        String max="";
        for(String s1:st){
            if(s1.length()>max.length())
            max=s1;
        }
        System.out.println(max);
    }
}