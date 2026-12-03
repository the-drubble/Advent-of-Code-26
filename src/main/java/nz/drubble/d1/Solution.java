package nz.drubble.d1;


import java.util.*;
import java.util.stream.Stream;

import nz.drubble.utils.Util;

import java.io.IOException;

public class Solution {
    public static void main(String[] args) throws IOException {
        System.out.println("TOP 3 SOL: " + top3IdsSol());
        System.out.println("BOTTOM 3 SOL: " + bottom3IdsSol());
    } 

    private static long bottom3IdsSol() throws IOException {
        long x = getLeaderBoard().descendingSet()
            .stream()
            .limit(3)
            .mapToInt(e->e.getKey())
            .reduce(1, (a,b)->a*b);
            return x;
    }

    public static long top3IdsSol() throws IOException {
        long x = getLeaderBoard()
            .stream()
            .limit(3)
            .mapToInt(e->e.getKey())
            .reduce(1, (a,b)->a*b);
            return x;
    }

    public static TreeSet<Map.Entry<Integer, Integer>> getLeaderBoard() throws IOException {
        Map<Integer, Integer> hm = new HashMap<>();
        TreeSet<Map.Entry<Integer, Integer>> leaderboard 
            = new TreeSet<>(
                (a, b)->{
                    int v = Integer.compare(b.getValue(), a.getValue());
                    if (v != 0) return v;
                    return Integer.compare(a.getKey(), b.getKey());
                }
            );
            
        try (Stream<String> ids = Util.getLinesAsStreamOfStrings("input_d1.txt")) {
            ids.forEach(e->{
                
                int id = Integer.parseInt(e);
                int oldFreq = hm.getOrDefault(id, 0);
                
                if (oldFreq > 0) leaderboard.remove(Map.entry(id, oldFreq));

                int newFreq = oldFreq + 1;

                hm.put(id, newFreq);
                leaderboard.add(Map.entry(id, newFreq));
            });
        }

        return leaderboard;
    }
}
