package ox02;
// 창영이는 강산이의 비밀번호를 훔치기 위해서 강산이가 사용하는 컴퓨터에 키로거를 설치했다.
// 며칠을 기다린 끝에 창영이는 강산이가 비밀번호 창에 입력하는 글자를 얻어냈다.
//
// 키로거는 사용자가 키보드를 누른 명령을 모두 기록한다. 따라서, 강산이가 비밀번호를 입력할 때, 화살표나 백스페이스를 입력해도 정확한 비밀번호를 알아낼 수 있다.
//
// 강산이가 비밀번호 창에서 입력한 키가 주어졌을 때, 강산이의 비밀번호를 알아내는 프로그램을 작성하시오.
// 강산이는 키보드로 입력한 키는 알파벳 대문자, 소문자, 숫자, 백스페이스, 화살표이다.
//
// 입력
// 첫째 줄에 테스트 케이스의 개수가 주어진다. 각 테스트 케이스는 한줄로 이루어져 있고, 강산이가 입력한 순서대로 길이가 L인 문자열이 주어진다.
// (1 ≤ L ≤ 1,000,000) 강산이가 백스페이스를 입력했다면, '-'가 주어진다. 이때 커서의 바로 앞에 글자가 존재한다면, 그 글자를 지운다.
// 화살표의 입력은 '<'와 '>'로 주어진다.
// 이때는 커서의 위치를 움직일 수 있다면, 왼쪽 또는 오른쪽으로 1만큼 움직인다.
// 나머지 문자는 비밀번호의 일부이다. 물론, 나중에 백스페이스를 통해서 지울 수는 있다.
// 만약 커서의 위치가 줄의 마지막이 아니라면, 커서 및 커서 오른쪽에 있는 모든 문자는 오른쪽으로 한 칸 이동한다.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.stream.Collectors;

/**
 * 2
 * input
 * <<BP<A>>Cd-
 * ThIsIsS3Cr3t
 * output
 * BAPC
 * ThIsIsS3Cr3t
 * 1,000,000
 */

// 화살표의 입력과 백스페이스에 대한 입력으로 인해 기존에 있는 문자가 추가.
// 추가하려는 위치 뒤에 문자가 n가 존재하고 이 경우가, 총 N번 존재할 수 있다.
// 요소 사이에 삽입 연산이 O(1)인 자료구조를 사용해야한다 -> 연결 리스트
public class P5397 {

    public static void main() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());

        for (int i = 0; i < n; i++) {
            LinkedList<Character> list = new LinkedList<>();
            ListIterator<Character> iterator = list.listIterator();
            // a b c
            for (char c : reader.readLine().toCharArray()) {
                if (c == '>') {
                    if (iterator.hasNext()) {
                        iterator.next();
                    }
                } else if (c == '<') {
                    if (iterator.hasPrevious()) {
                        iterator.previous();
                    }
                } else if (c == '-') {
                    if (iterator.hasPrevious()) {
                        iterator.previous();
                        iterator.remove();
                    }
                } else {
                    iterator.add(c);
                }
            }

            String result = list.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining());

            System.out.println(result);

        }

    }
}