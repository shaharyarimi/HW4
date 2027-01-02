package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;

public class B4 implements Iterator<String> {
	
    private String[] strings;
    private int k;
    private  int index;
    public B4(String[] strings, int k){
        this.strings = strings;
        this.k = k;
        this.index = 0;
    }

    @Override
    public boolean hasNext(){
        if(index<strings.length*k)
            return true;
        return false;
    }

    @Override
    public String next(){
        String curr = strings[index%strings.length];
        index++;
        return curr;
    }
}
