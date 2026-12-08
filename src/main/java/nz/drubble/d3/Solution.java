package nz.drubble.d3;

import nz.drubble.utils.Util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class Solution {
    // TODO: needs cleaning and effeciency improvments

    private static final String filename = "input_d3.txt";
    private static HashSet<Square> completedHashCache = new HashSet<>();
    private static final List<String> forrest = Util.getLinesAsListOfStrings(filename);
    private static final int xLengthOfForrest = forrest.getFirst().length();
    private static final int yLengthOfForrest = forrest.size();
    public static void main(String[] args) {
        part1();
        completedHashCache.clear();
        part2();

    }

    public static void part1() {
        finder();
        System.out.println("PART 1:" + completedHashCache.size());
    }

    public static void part2() {
        List<Coordinate> coordinates = coordinatesOfTreesList();
        for (Coordinate a : coordinates) {
            for (Coordinate b : coordinates) {
                if (a.equals(b)) continue;
                int dx = b.x() - a.x();
                int dy = b.y() - a.y();

                if ((dx+dy)%2 != 0) continue;

                int sumX = a.x() + b.x();
                int sumY = a.y() + b.y();
                int cxCoord = (sumX - dy)/2;
                int cyCoord = (sumY + dx)/2;
                int dxCoord = (sumX + dy)/2;
                int dyCoord = (sumY - dx)/2;

                Coordinate c = new Coordinate(cxCoord, cyCoord);
                Coordinate d = new Coordinate(dxCoord, dyCoord);
                if (checkIfTreeExistOn(a) && checkIfTreeExistOn(b) && checkIfTreeExistOn(c) && checkIfTreeExistOn(d)) {
                    completedHashCache.add(new Square(a,b,c,d));
                }
            }
        }
        System.out.println("PART 2:" + completedHashCache.size());
    }

    private static List<Coordinate> coordinatesOfTreesList() {
        // new ArrayList<>();
        java.util.concurrent.atomic.AtomicInteger stringIndex = new AtomicInteger(0);
        return Util.getLinesAsStreamOfStrings(filename).flatMap(e-> {
            int currYLevel = stringIndex.getAndIncrement();
            return IntStream.range(0, e.length()).
                    filter(i -> e.charAt(i) == '#').
                    boxed().map(el -> new Coordinate(el, currYLevel));
        }).toList();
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
    private static boolean checkIfTreeExistOn(Coordinate coordinate) {
        int x = coordinate.x();
        int y = coordinate.y();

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
    public Coordinate addCoordinates(Coordinate other) {
        return new Coordinate(this.x() + other.x(), this.y() + other.y());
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