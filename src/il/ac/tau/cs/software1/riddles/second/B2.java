package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2{
    private static int num;

    public A2 getA(int num){
        B2.num = num;
        return new B2();
    }
    @Override
    public String foo(String str){
        int len = str.length();
        return str.substring(0,len/(num+1));
    }
	
}
