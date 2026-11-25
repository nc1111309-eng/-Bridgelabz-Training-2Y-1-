package Stack;

class Stack1 {
    int top = 0;
    int arr[];

    public Stack1(int size) {
        this.top = -1;
         arr = new int[size];
    }

    void push(int x) {
        if (top == arr.length - 1) {
            System.out.println("stack full" + " ");
            return;
        }
        top++;
        arr[top] = x;
    }

    public void display() {
        if (top == -1) {
            System.out.println("stack empty");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i] + " ");
        }
    }public void peek(){
        if (top==-1){
            System.out.println("stack empty");
            return;
        }
        System.out.println("top element:"+arr[top]);
    }
    public void pop(){
        if (top==-1){
            System.out.println("stack empty");
            return;
        }
        System.out.println("remove element:"+arr[top]);
        top--;
    }


}
    public class Main {
        static void main() {
            Stack1 st = new Stack1(5);
            st.push(10);
            st.push(20);
            st.push(30);
            st.push(40);
            st.push(50);
            st.display();
            st.peek();
            st.pop();


            int num[]= new int[5];
            num[0]=3;
            num[1]= 5;
            for (int i = 0;i<num.length;i++){
                System.out.print(num[i]+" ");
            }

        }
    }
