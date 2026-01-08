package ox01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class P1919 {
    static void main() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String str1 = reader.readLine();
        String str2 = reader.readLine();

        int[] str1LengthArr = new int[26];
        for (char c : str1.toCharArray()) {
            str1LengthArr[c - 'a']++;
        }
        int[] str2LengthArr = new int[26];
        for (char c : str2.toCharArray()) {
            str2LengthArr[c - 'a']++;
        }

        int sum = 0;
        for (int i = 0; i < 26; i++) {
            sum += Math.abs(str1LengthArr[i] - str2LengthArr[i]);
        }

        System.out.println(sum);
    }

}
