package d1;


import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws IOException {
        
        Path inputFilePath = Path.of("input.txt");
        
        Map<Integer, Integer> hm = new HashMap<>();
        try (Stream<String> ids = Files.lines(inputFilePath)) {
            
            ids.forEach(e->{
                int x = Integer.parseInt(e);
                hm.merge(x, 1, (oldVal, newVal)->(oldVal+newVal));
            });
        }
        
        Map<Integer, Integer> top3MostCommonIds = hm.entrySet().stream().sorted((a, b)->b.getValue().compareTo(a.getValue())).limit(3).collect(Collectors.toMap(
            e -> e.getKey(), 
            e -> e.getValue()
        ));
        
    
        System.out.println(top3MostCommonIds);
        int x = top3MostCommonIds.keySet().stream().reduce(1, (a,b)->a*b);
        System.out.println(x);

    }    
}
