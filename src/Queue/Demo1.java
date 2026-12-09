package Queue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Demo1 {
    static void main() {
        Queue<Integer> q1 =  new ArrayBlockingQueue<>(4);
        q1.add(10);
        q1.add(20);
        q1.add(30);
        q1.add(40);

//        try{
//            q1.add(50);
//        }
//        catch (Exception e){
//        System.out.println(q1);}
        q1.offer(50);
        System.out.println(q1);
        q1.remove(10);
        System.out.println(q1);
        q1.poll();
        System.out.println(q1);
    }
}
