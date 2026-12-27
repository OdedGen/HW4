package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {
    private static String s;
    public B3(String s){
        super("");
        B3.s = s;
    }
    @Override
		public void foo(String s) throws Exception{
		if (s.equals(B3.s)){
			throw new B3(s);
		}
	}

    @Override
    public String getMessage(){
        return s;
    } 

}