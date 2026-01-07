package ox01;

import java.io.*;

public class p10808 {

    static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        char[] alphabets = reader.readLine().toCharArray();
        int start = 'a';
        int end = 'z';

        int[] answer = new int[end - start + 1];
        for (char alphabet : alphabets) {
            answer[alphabet - 'a']++;
        }


        for (int i = 0; i < answer.length; i++) {
            System.out.print(answer[i] + " ");
        }
    }
}