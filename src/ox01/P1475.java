package ox01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// 필요 세트 수를 구하는 문제
// 하나의 세트에 0 ~ 9가 적혀있다.
// 9는 6을 뒤집어서 이용 가능
// -> 9를 6로 취급해서 카운팅
// -> 1 ~ 9까지의 수 중 가장 큰 숫자가 필요한 세트의 개수가 될 것이다. 6일 경우 2를 나눈 수이다.
public class P1475 {
    static void main() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        char[] numbers = br.readLine().toCharArray();
        int [] counts = new int[10];
        int result = 0;
        for (char number : numbers) {
            int n = number - '0';
            // 6이나 9가 한번 등장할 경우도 존재한다.
            if (n == 9 || n == 6) {
                counts[6]++;
                result = Math.max(result, Math.max(counts[6] / 2, 1));
            } else {
                counts[n]++;
                result = Math.max(result, counts[n]);
            }
        }
        System.out.println(result);

    }
}
