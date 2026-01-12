package com.example.samplesb;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Deque<Integer> d = new ArrayDeque<>();
        d.removeFirst();
        d.removeFirst();

        List<Integer> list = new ArrayList<>();

        int [][] grid = new int[3][2];
        grid[0] = new int[]{0,1};
        grid[1] = new int[]{0,2};
        grid[2] = new int[]{1,3};

        Map<Integer, List<Integer>> m = new HashMap<>();

        for (int [] internal: grid) {
            m.computeIfAbsent(internal[0], k -> new ArrayList<>()).add(internal[1]);
        }
        System.out.println(m);
    }

    public boolean isValid(String s) {
        Deque<Character> d = new ArrayDeque<>();
        int [] min1s = new int[]{1,2};
        int total = Arrays.stream(min1s).sum();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(' || c == '{' || c == '[') {
                d.push(c);
            } else if (d.isEmpty()) {
                return false;
            } else if (c == ')' && d.peek() == '(') {
                d.pop();
            } else if (c == '}' && d.peek() == '{') {
                d.pop();
            } else if (c == ']' && d.peek() == '[') {
                d.pop();
            }
        }

        return d.isEmpty();
    }

    public String reverseVowels(String s) {

        char [] chars = s.toCharArray();
        int l = 0, r = s.length()-1;

        while (r > l) {
            char lc = chars[l];
            char rc = chars[r];

            int leftIndex = "AEIOUaeiou".indexOf(lc);
            int rightIndex = "AEIOUaeiou".indexOf(rc);
            if (leftIndex != -1 && rightIndex == -1) {
                r--;
            } else if (leftIndex == -1 && rightIndex != -1) {
                l++;
            } else if (leftIndex != -1) {
                // swap
                r--;
                l++;
            } else {
                r--;
                l++;
            }
        }

        return new String(chars);
    }
}
