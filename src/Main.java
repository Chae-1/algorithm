import java.util.*;
import java.io.*;


// 삽입 연산이 O(1)인 자료구조를 사용해야한다.
// 연결 리스트를 사용

public class Main {

    class Node {
        char alphabet;
        Node right;
        Node left;

        public Node(char alphabet, Node right, Node left) {
            this.alphabet = alphabet;
            this.right = right;
            this.left = left;
        }
    }

    class DoubleLinkedList {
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
            // 커서의 위치가
            // 0번째 위치를 나타내는 더미일 경우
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

            Node afterMovePos = cursor.left;

            afterMovePos.right = null;
            cursor.left = null;

            cursor = afterMovePos;
        }

        //
        public void pushLeft(char c) {

            Node node = new Node(c, cursor.right, cursor);
            this.cursor = node;
        }


    }


    public static void main(String[] args) throws IOException{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    }
}