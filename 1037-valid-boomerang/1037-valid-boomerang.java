class Solution {
    public boolean isBoomerang(int[][] points) {
        long x1 = points[0][0], y1 = points[0][1];
        long x2 = points[1][0], y2 = points[1][1];
        long x3 = points[2][0], y3 = points[2][1];

        // Returns true when the three points are not collinear
        return (x2 - x1) * (y3 - y1) != (y2 - y1) * (x3 - x1);
    }
}