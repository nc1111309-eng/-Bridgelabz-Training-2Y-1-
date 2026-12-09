package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Demo2 {
    static void main() {
        Queue<Integer> q1 = new LinkedList<>();

        //    q1.remove();//its give Execption without giving values
//        try{
//            q1.remove();
//        }
//        catch (Exception e){
//            System.out.println(q1);
//        }
        q1.poll();
    }
}
