package org.example;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class Solution {
    public static int solution(int[] fruits, int[] baskets) {

        List<Integer> basketList = new ArrayList<>();
        for (int i = 0; i < baskets.length; i++) {
            basketList.add(baskets[i]);

        }

        AtomicInteger counter = new AtomicInteger();
        List<Pair<Integer, Integer>> basketsIndices = basketList.stream()
                .map(basket -> new Pair<>(basket, counter.getAndIncrement()))
                .sorted((first, second) -> Objects.equals(
                        first.left,
                        second.right
                ) ? Integer.compare(
                        first.right,
                        second.right
                ) : Integer.compare(first.left, second.left)).toList();

        basketsIndices.forEach(System.out::println);

        return 0;
    }

    public static void main(String[] args) {

        int[] fruitCounts = {1, 2, 3, 4};
        int[] baskets = {1, 2, 3, 4, 4, 5, 6, 6, 6};
        solution(fruitCounts, baskets);

    }
}