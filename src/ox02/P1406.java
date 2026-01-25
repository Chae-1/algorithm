package ox02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class P1406 {
    static class Node {
        char alphabet;
        Node right;
        Node left;

        public Node(char alphabet, Node right, Node left) {
            this.alphabet = alphabet;
            this.right = right;
            this.left = left;
        }
    }

    static class DoubleLinkedList {
        // 맨 앞을 가르키는 노드
        Node dummy;
        Node cursor;

        public DoubleLinkedList(String str) {
            this.dummy = new Node('-', null, null);
            this.cursor = dummy;

            if (str == null || str.isBlank()) {
                return;
            }

            for (char c : str.toCharArray()) {
                Node lastChar = new Node(c, null, null);
                cursor.right = lastChar;
                lastChar.left = cursor;
                // 커서를 맨 마지막 위치로 이동
                cursor = lastChar;
            }
        }

        public void moveLeft() {
            // 커서의 위치가 0번째 위치를 나타내는 더미일 경우
            if (cursor == dummy) {
                return ;
            }
            cursor = cursor.left;
        }

        public void moveRight() {
            // 커서의 위치가 이미 마지막일 경우
            if (cursor.right == null) {
                return ;
            }
            cursor = cursor.right;
        }


        // a b c d e f
        // 커서의 위치가 f 뒤에 있다고 했을 때,
        // 커서의 왼쪽를 지우기 위해서는 현재 노드에 있는 노드를 리스트에서 삭제
        public void removeLeft() {
            // 커서가 이미 맨 앞에 있는 경우
            if (cursor == dummy) {
                return ;
            }
            // 커서가 중간에 있을 경우
            Node afterMovePos = cursor.left;
            if (cursor.right != null) {
                afterMovePos.right = cursor.right;
                cursor.right.left = afterMovePos;
            } else {
                afterMovePos.right = null;
                cursor.left = null;
            }
            // 현재 커서가 마지막에 있을 경우,
            cursor = afterMovePos;
        }

        public void pushLeft(char c) {
            Node node = new Node(c, null, null);
            Node right = cursor.right;
            if (right != null) {
                right.left = node;
                cursor.right = node;

                node.right = right;
                node.left = cursor;
            } else {
                cursor.right = node;
                node.left = cursor;
            }
            cursor = cursor.right;
        }

        public String toString() {
            Node current = dummy.right;
            StringBuilder sb = new StringBuilder();

            while (current != null) {
                sb.append(current.alphabet);
                current = current.right;
            }

            return sb.toString();
        }
    }


    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String startLine = reader.readLine();
        int n = Integer.parseInt(reader.readLine());
        DoubleLinkedList list = new DoubleLinkedList(startLine);

        for (int i = 0; i < n; i++) {
            String[] commands = reader.readLine().split(" ");
            if (commands[0].equals("L")) {
                list.moveLeft();
            } else if (commands[0].equals("D")) {
                list.moveRight();
            } else if (commands[0].equals("B")) {
                list.removeLeft();
            } else if (commands[0].equals("P")){
                char value = commands[1].charAt(0);
                list.pushLeft(value);
            }
        }

        System.out.println(list.toString());
    }
}
