package ox04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class P10845 {

    public static class Queue {
        Deque<Integer> queue = new ArrayDeque<>();

        public int empty() {
            return queue.isEmpty() ? 1 : 0;
        }

        public int size() {
            return queue.size();
        }

        public int front() {
            if (empty() == 1) {
                return -1;
            }
            return queue.getLast();
        }

        public int back() {
            if (empty() == 1) {
                return -1;
            }
            return queue.getFirst();
        }

        public int pop() {
            if (empty() == 1) {
                return -1;
            }
            return queue.pop();
        }

        public void push(int x) {
            queue.push(x);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(reader.readLine());
        Queue queue = new Queue();
        for (int i = 0; i < n; i++) {
            String[] commands = reader.readLine().split(" ");
            String command = commands[0];
            if (command.equals("push")) {
                queue.push(Integer.parseInt(commands[1]));
            } else if (command.equals("front")) {
                System.out.println(queue.front());
            } else if (command.equals("back")) {
                System.out.println(queue.back());
            } else if (command.equals("size")) {
                System.out.println(queue.size());
            } else if (command.equals("pop")) {
                System.out.println(queue.pop());
            } else if (command.equals("empty")) {
                System.out.println(queue.empty());
            }
        }
    }
}
