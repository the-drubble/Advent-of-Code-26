package nz.drubble.d3;

import nz.drubble.utils.Util;

import javax.swing.text.Position;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Solution {

    private static HashSet<Coordinate> completedHashMapCache = new HashSet<>();
    private static final List<String> forrest = Util.getLinesAsListOfStrings("input_d3.txt");
    private static final int xLengthOfForrest = forrest.getFirst().length();
    private static final int yLengthOfForrest = forrest.size();
    public static void main(String[] args) {
        // for (var el : Util.getLinesAsListOfStrings("input_d3.txt"))
        //     System.out.println(el);
        System.out.println(yLengthOfForrest);
    }

    public static void part1() {

    }

    public static void part2() {
        
    }
    
    
    private static void thing(int x, int y, int d) {
        Coordinate O = new Coordinate(x, y);
        Coordinate T = new Coordinate(x, y+d);
        Coordinate B = new Coordinate(x, y-d);
        Coordinate L = new Coordinate(x-d, y);
        Coordinate R = new Coordinate(x+d, y);
        Coordinate TR = T.addX(d);
        Coordinate TL = T.addX(-d);
        Coordinate BR = B.addX(d);
        Coordinate BL = B.addX(-d);

        /*
        O, R, TR, T
        O, L, TL, T
        O, R, BR, B
        O, L, BL, B
         */

        Square TRS = new Square(new Coordinate[]{O, R, TR, T});
        Square TLS = new Square(new Coordinate[]{O, L, TL, T});
        Square BRS = new Square(new Coordinate[]{O, R, BR, B});
        Square BLS = new Square(new Coordinate[]{O, L, BL, B});
    }
    


    private static int[] findMaxDistanceFromPoint(int x, int y) {
        return null;
    }

    public static int getxLengthOfForrest() {
        return xLengthOfForrest;
    }
    public static int getyLengthOfForrest() {
        return yLengthOfForrest;
    }

    // /**
    //  * always returns 4 corners in Coordinate
    //  * (x,y),
    //  * (x+d, y),
    //  * (x, y+d),
    //  * (x+d, y+d)
    //  * @param x
    //  * @param y
    //  * @return
    //  */
    // private static Coordinate[] getCornersGivenTwoPointsAndDist(int x, int y, int d) {
    //     return new Coordinate[]{
    //             new Coordinate(x, y),
    //             new Coordinate(x+d, y),
    //             new Coordinate(x, y+d),
    //             new Coordinate(x+d, y+d),
    //     };
    // }
    //
    // private static Coordinate[] getCornersGivenACoordinateAndDist(Coordinate coordinate, int d) {
    //     return getCornersGivenTwoPointsAndDist(coordinate.x(), coordinate.y(), d);
    // }
}


record Coordinate(int x, int y){
    public Coordinate add(int x, int y) {
        return new Coordinate(this.x()+x, this.y()+y);
    }
    public Coordinate addX(int x) {
        return add(x, 0);
    }
    public Coordinate addY(int y) {
        return add(0, y);
    }
}

record Square(Coordinate[] coordinates) {
    public Square {
        if (coordinates.length != 4) throw new IllegalArgumentException("bad square");
    }
}