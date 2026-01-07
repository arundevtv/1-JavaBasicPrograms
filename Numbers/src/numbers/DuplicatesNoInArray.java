package numbers;
import java.util.Set;
import java.util.HashSet;
public class DuplicatesNoInArray {


class Main {
    public static void main(String[] args) {
        int [] num={3,5,6,5,7,9,2,7};
        
        Set<Integer> check=new HashSet<>();
        Set<Integer> target=new HashSet<>();
        
        for(Integer no:num){
           
            if(!check.add(no)){
                target.add(no);
            }
            
        }
        System.out.println("duplicates"+target);
        System.out.println("with out duplicates"+check);
		    }
		}

	

}
