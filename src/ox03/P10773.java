package ox03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class P10773 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine());

        // 0이 입력되면 마지막에 삽입된 데이터를 지운다.
        // 마지막에 삽입된 데이터가 먼저 삭제되는 자료구조
        // LIFO -> Stack
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < k; i++) {
            int n = Integer.parseInt(br.readLine());
            if (n == 0) {
                deque.pop();
            } else {
                deque.push(n);
            }
        }


        int sum = deque.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(sum);

    }
}
