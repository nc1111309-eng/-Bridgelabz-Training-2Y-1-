package Stack;

public class Node {
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
    class Stack {

        Node top = null;

        void push(int x) {
            Node a = new Node(10);
            a.next = top;
            top = a;
        }

        void display() {
            Node temp = top;
            while (temp != null) {
                System.out.println(temp.data + "");
                temp = temp.next;
            }
        }

        static void main() {
            Stack st = new Stack();
                st.push(10);
                st.push(20);
                st.push(30);
            st.display();
            }
        }



