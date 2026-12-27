package il.ac.tau.cs.software1.riddles.first;


public class B1 extends A1{

@Override
public String foo(){
    String str = new C1().foo();
    return str.substring(0,str.length() -1);
    
}

}
