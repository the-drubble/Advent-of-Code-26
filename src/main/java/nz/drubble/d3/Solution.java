package nz.drubble.d3;

import nz.drubble.utils.Util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Solution {

    private static HashSet<Square> completedHashCache = new HashSet<>();
    private static final List<String> forrest = Util.getLinesAsListOfStrings("input_d3.txt");
    private static final int xLengthOfForrest = forrest.getFirst().length();
    private static final int yLengthOfForrest = forrest.size();
    public static void main(String[] args) {
        part1();
    }

    public static void part1() {
        finder();
        System.out.println(completedHashCache.size());
    }

    public static void part2() {

    }

    private static void finder() {
        for (int y = 0; y < yLengthOfForrest; y++) {
            for (int x = 0; x < yLengthOfForrest; x++) {
                if (checkIfTreeExistOn(x, y)) {
                    findSquares(x, y);
                }
            }
        }
    }

    private static void findSquares(int x, int y) {
        for (int d = 1; d < xLengthOfForrest; d++) {
            checkForSquare(x, y, d);
        }
    }


    private static void checkForSquare(int x, int y, int d) {
        // TODO: this can be simplifed, just left it like this because im lazy rn
        if (checkIfTreeExistOn(x+d, y+d) && checkIfTreeExistOn(x+d, y) && checkIfTreeExistOn(x, y+d)) {
            completedHashCache.add(new Square(new Coordinate(x,y), new Coordinate(x+d, y), new Coordinate(x, y+d), new Coordinate(x+d, y+d)));
        }
        if (checkIfTreeExistOn(x-d, y-d) && checkIfTreeExistOn(x-d, y) && checkIfTreeExistOn(x, y-d)) {
            completedHashCache.add(new Square(new Coordinate(x,y), new Coordinate(x-d, y), new Coordinate(x, y-d), new Coordinate(x-d, y-d)));
        }
        if (checkIfTreeExistOn(x+d, y-d) && checkIfTreeExistOn(x+d, y) && checkIfTreeExistOn(x, y-d)) {
            completedHashCache.add(new Square(new Coordinate(x,y), new Coordinate(x+d, y), new Coordinate(x, y-d), new Coordinate(x+d, y-d)));
        }
        if (checkIfTreeExistOn(x-d, y+d) && checkIfTreeExistOn(x-d, y) && checkIfTreeExistOn(x, y+d)) {
            completedHashCache.add(new Square(new Coordinate(x,y), new Coordinate(x-d, y), new Coordinate(x, y+d), new Coordinate(x-d, y+d)));
        }
    }
    private static boolean checkIfTreeExistOn(int x, int y) {
        if (x >= xLengthOfForrest || y >= yLengthOfForrest || x < 0 || y < 0) return false;
        return forrest.get(y).charAt(x) == '#';
    }

}


record Coordinate(int x, int y) implements Comparable<Coordinate> {
    public Coordinate add(int x, int y) {
        return new Coordinate(this.x()+x, this.y()+y);
    }
    public Coordinate addX(int x) {
        return add(x, 0);
    }
    public Coordinate addY(int y) {
        return add(0, y);
    }

    @Override
    public int compareTo(Coordinate other) {
        int res = Integer.compare(this.x(), other.x());
        return res != 0 ? res : Integer.compare(this.y(), other.y());
    }
}

record Square(List<Coordinate> coordinates) {
    public Square {
        if (coordinates.size() != 4) throw new IllegalArgumentException("bad square");
    }
    public Square(Coordinate... coordinates) {
        this(Arrays.stream(coordinates).sorted().toList());
    }
}