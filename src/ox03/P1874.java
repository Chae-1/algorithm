package ox03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

// 스택 (stack)은 기본적인 자료구조 중 하나로, 컴퓨터 프로그램을 작성할 때 자주 이용되는 개념이다.
// 스택은 자료를 넣는 (push) 입구와 자료를 뽑는 (pop) 입구가 같아
// 제일 나중에 들어간 자료가 제일 먼저 나오는 (LIFO, Last in First out) 특성을 가지고 있다.
//
// 1부터 n까지의 수를 스택에 넣었다가 뽑아 늘어놓음으로써, 하나의 수열을 만들 수 있다.
// 이때, 스택에 push하는 순서는 반드시 오름차순을 지키도록 한다고 하자.
// 임의의 수열이 주어졌을 때 스택을 이용해 그 수열을 만들 수 있는지 없는지, 있다면 어떤 순서로 push와 pop 연산을 수행해야 하는지를 알아낼 수 있다.
// 이를 계산하는 프로그램을 작성하라.
public class P1874 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine());
        Deque<Integer> stack = new ArrayDeque<>();
        Queue<Character> answer = new ArrayDeque<>();

        int lastPushNumber = 0;
        boolean isSuccess = true;
        for (int i = 0; i < k; i++) {
            int n = Integer.parseInt(br.readLine());
            // 마지막으로 삽입한 수가 n보다 작은 경우, n까지 삽입한다.
            // 1) 스택에 아무런 숫자가 없을 경우: 처음 등장한 수가 4이면, 그 수만큼은 채워놔야한다.
            // 2) 스택에 이미 숫자가 있을 경우
            // 2-1) 그 수가, n보다 크거나 같은 경우: 삽입하지 않고 pass
            // 2-2) 그 수가, n보다 작은 경우: n까지 쌓으면 된다.
            while (stack.isEmpty() || stack.getFirst() < n) {
                stack.push(++lastPushNumber);
                answer.add('+');
            }

            // 최상단에 있는 값을 제외시킨다. 단, 최상단에 있는 값이 n이 아니라면, 주어진 수열을 만족할 수 없다.
            if (stack.getFirst() == n) {
                stack.pop();
                answer.add('-');
            } else {
                isSuccess = false;
                break;
            }
        }

        if (isSuccess) {
            while (!answer.isEmpty()) {
                System.out.println(answer.poll());
            }
        } else {
            System.out.println("NO");
        }
    }
}
