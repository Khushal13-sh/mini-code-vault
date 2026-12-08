
/*
 * Problem: Rectangle Area
 *
 * Description:
 * Given the coordinates of two rectangles, calculate the total
 * area covered by both rectangles.
 *
 * Approach: Geometry
 *
 * 1. Calculate the area of the first rectangle.
 *
 * 2. Calculate the area of the second rectangle.
 *
 * 3. Find the overlapping width:
 *    min(ax2, bx2) - max(ax1, bx1)
 *
 * 4. Find the overlapping height:
 *    min(ay2, by2) - max(ay1, by1)
 *
 * 5. If both overlapping dimensions are positive, calculate
 *    the overlapping area.
 *
 * 6. Subtract the overlapping area from the sum of both
 *    rectangle areas to avoid counting it twice.
 */

public class RectangleArea {

    public int computeArea(int ax1, int ay1, int ax2, int ay2,
                           int bx1, int by1, int bx2, int by2) {

        int area1 = (ax2 - ax1) * (ay2 - ay1);

        int area2 = (bx2 - bx1) * (by2 - by1);

        int overlapWidth = Math.min(ax2, bx2) - Math.max(ax1, bx1);

        int overlapHeight = Math.min(ay2, by2) - Math.max(ay1, by1);

        int overlapArea = 0;

        if (overlapWidth > 0 && overlapHeight > 0) {
            overlapArea = overlapWidth * overlapHeight;
        }

        return area1 + area2 - overlapArea;
    }

    public static void main(String[] args) {

        RectangleArea solution = new RectangleArea();

        System.out.println(solution.computeArea(
            -3, 0, 3, 4,
             0, -1, 9, 2
        )); // 45

        System.out.println(solution.computeArea(
            -2, -2, 2, 2,
            -2, -2, 2, 2
        )); // 16

        System.out.println(solution.computeArea(
            0, 0, 2, 2,
            3, 3, 5, 5
        )); // 8
    }
}
