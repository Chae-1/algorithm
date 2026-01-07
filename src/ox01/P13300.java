package ox01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class P13300 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String[] commands = reader.readLine().split(" ");

        int n = Integer.parseInt(commands[0]);
        int k = Integer.parseInt(commands[1]);
        // 성별, 학년별 학생 수를 저장하기 위한 배열
        int[][] genderGrade = new int[2][7];

        int answer = 0;
        //  학생들을 모두 배정하기 위해 필요한 최소한의 방의 수를 출력한다.
        for (int i = 0; i < n; i++) {
            String[] lines = reader.readLine().split(" ");

            int gender = Integer.parseInt(lines[0]);
            int grade = Integer.parseInt(lines[1]);
            genderGrade[gender][grade]++;
        }

        for (int gender = 0; gender < 2; gender++) {
            for (int grade = 1; grade < 7; grade++) {
                answer += Math.ceil(((double)genderGrade[gender][grade] / k));
            }
        }

        System.out.println(answer);
    }
}
