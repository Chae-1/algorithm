package ox03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class P10828 {

    static class Stack {

        int[] arr = new int[10001];
        int size = -1;

        public void push(int x) {
            arr[++size] = x;
        }

        public int pop() {
            if (empty() == 1) {
                return -1;
            }

            return arr[size--];
        }


        public int size() {
            return size + 1;
        }

        public int empty() {
            return size == -1 ? 1: 0;
        }

        public int top() {
            if (empty() == 1) {
                return -1;
            }
            return arr[size];
        }
    }


    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Stack stack = new Stack();
        int n = Integer.parseInt(reader.readLine());
        for (int i = 0; i < n; i++) {
            String[] commands = reader.readLine().split(" ");
            String command = commands[0];
            if (command.equals("push")) {
                int number = Integer.parseInt(commands[1]);
                stack.push(number);
            } else if (command.equals("top")) {
                System.out.println(stack.top());
            } else if(command.equals("size")) {
                System.out.println(stack.size());
            } else if(command.equals("pop")) {
                System.out.println(stack.pop());
            } else if (command.equals("empty")) {
                System.out.println(stack.empty());
            }
        }
    }
}
