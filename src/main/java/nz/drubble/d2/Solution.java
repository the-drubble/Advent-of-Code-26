package nz.drubble.d2;

import nz.drubble.utils.Util;
import java.io.IOException;


public class Solution {
    public static char[] pathSection = "roygbv".toCharArray();
    
    public static void main(String[] args) throws IOException {
        String input = Util.getLinesAsListOfStrings("input_d2.txt").get(0);
        System.out.print("p1: ");
        part1(input.toCharArray());
        System.out.print("p2: ");
        part1(part2(input));
    }

    public static void part1(char[] key) {
        int d = 0;
        int i = 0;
        int j = 0;
        boolean firstCheck = true;

        while (true) {;
            if (pathSection[i%pathSection.length] != key[j] || firstCheck) {
                d+=1;
                i+=1;
                firstCheck = false;
            }
            else {
                j+=1;
                firstCheck = true;
                if (j == key.length) break;
            }
        }

        System.out.println("distance: " + d);

    }

    public static char[] part2(String key) {
        CharBucket charBucket = new CharBucket(key);
        char[] newInput = new char[key.length()];
        int i = 0;
        int j = 0;
        while (!charBucket.isBucketEmpty()) {
            if (charBucket.pull(pathSection[i])) {
                newInput[j++] = pathSection[i];
            } else {
                i = Math.floorMod(i-=1, pathSection.length);
            }
        }
        return newInput;        
    }
}
