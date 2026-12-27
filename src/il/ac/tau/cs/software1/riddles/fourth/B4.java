package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
public class B4 implements Iterator<String>{
    private String[] strings;
    private int k;
    private int currentIndex = 0;
    public B4(String[] strings, int k){
        this.strings = strings;
        this.k = k * strings.length;
    }

    public boolean hasNext() {
        return currentIndex < k;
        }
    public String next() {
        return strings[(currentIndex++) % strings.length];
        }
}
    
	

