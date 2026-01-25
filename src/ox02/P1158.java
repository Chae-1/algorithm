package ox02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class P1158 {
    public static void main(String[] args) throws IOException {
        // 첫번째 위치에서 k번째 뒤에 있는 원소를 제거하고,
        // 그 원소를 삭제한 위치에서 k번째 뒤에 있는 원소를 제거하는 것을 원소가 모두 없어질 때 까지 반복한다.
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String[] line = reader.readLine().split(" ");
        int n = Integer.parseInt(line[0]);
        int k = Integer.parseInt(line[1]);

        // k번째 위치에서 원소를 제거했을 때, O(1)이
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            list.add(i + 1);
        }
        List<Integer> answer = new ArrayList<>();
        while (!list.isEmpty()) {
            // 0 ~ k-1번째에 있는 원소를 마지막에 위치시킨다.
            // 원으로 둘러쌓여있기 떄문이다.
            for (int i = 0; i < k - 1; i++) {
                // 만약에 next를 호출하지 못한다면, 처음 위치로 되돌아가야한다.
                Integer remove = list.remove();
                list.addLast(remove);
            }

            // k번째 위치하는 원소를 꺼내서, answer에 넣는다.
            Integer removed = list.remove();
            answer.add(removed);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("<");
        answer.stream()
                .forEach(c -> sb.append(c + ", "));

        int deleIndex = sb.length();
        sb.delete(deleIndex - 2, deleIndex);
        sb.append(">");

        System.out.println(sb);
    }

}
