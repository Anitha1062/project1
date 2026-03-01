import java.util.ArrayList;
import java.util.Iterator;
public static boolean prime(int n){
    if(n<2) return false;
    for(int i=2;i<=n/2;i++){
        if(n%i==0)
            return false;
    }
        return true;
    }

public static void main(String[]args){
ArrayList<Integer> a1=new ArrayList<>();
a1.add(2);
a1.add(5);
a1.add(6);
a1.add(3);
a1.add(7);
a1.add(8);
a1.add(9);
a1.add(11);
a1.add(15);
System.out.println(a1);
Iterator<Integer> itr=a1.iterator();
while(itr.hasNext()){
    int i=itr.next();
    if(prime(i)){
        a1.remove(Integer);
        itr.remove();
    }
}
System.out.println(itr.next());   //NoSuchElement
System.out.println(a1);
}