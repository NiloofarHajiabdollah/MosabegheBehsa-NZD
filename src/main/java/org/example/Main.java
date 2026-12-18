package org.example;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // لیست می‌تواند در چند خط باشد؛ براکت بسته پایان ورودی است.
        StringBuilder input = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            input.append(line).append(' ');
            if (line.contains("]")) {
                break;
            }
        }

        String list = input.toString().trim();
        if (!list.startsWith("[") || !list.endsWith("]")) {
            System.err.println("Enter a list in brackets, for example: [2, 0, 0]");
            return;
        }

        String contents = list.substring(1, list.length() - 1).trim();
        String[] values = contents.isEmpty() ? new String[0] : contents.split(",", -1);
        int n = values.length;
        long[] temples = new long[n];
        try {
            for (int i = 0; i < n; i++) {

                temples[i] = Long.parseLong(values[i].trim());
                if (temples[i] < 0) {
                    throw new NumberFormatException();
                }
            }
        } catch (NumberFormatException e) {
            System.err.println("Each item must be a non-negative integer within the long range.");
            return;
        }

        Queue<Integer> queue = new LinkedList<>();

        // معبدهایی که حداقل 2 سنگ دارند
        for (int i = 0; i < n; i++) {
            if (temples[i] >= 2) {

                queue.add(i);
            }
        }

        while (!queue.isEmpty()) {

            int i = queue.poll();

            // چند بار می‌تواند مراسم را انجام دهد؟
            long transfers = temples[i] / 2;

            if (transfers == 0)
                continue;

            // برای هر بار:
            // 2 سنگ از خودش کم می‌شود
            // 1 سنگ به معبد بعدی می‌رود
            temples[i] -= transfers * 2;

            int next = (i + 1) % n;

            long before = temples[next];

            temples[next] += transfers;

            // اگر معبد بعدی قبلاً کمتر از 2 بوده
            // و الان به 2 یا بیشتر رسیده، وارد صف شود
            if (before < 2 && temples[next] >= 2) {
                queue.add(next);
            }
        }

        // ساخت خروجی 0 و 1
        StringBuilder answer = new StringBuilder();

        for (long x : temples) {
            if (x == 0)
                answer.append('0');
            else
                answer.append('1');
        }

        System.out.println(answer);
    }
}
