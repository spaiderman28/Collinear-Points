import javax.sound.sampled.Line;
import java.util.ArrayList;
import java.util.Arrays;

/******************************************************************************
 *  FastCollinearPoints.java                          *** STUDENT FILE ***
 *
 *  Finds every maximal line segment that connects 4 or more points, using
 *  a sorting-based algorithm that is much faster than brute force.
 *
 *  THE IDEA
 *  Given a point p, decide whether p is part of a set of 4 or more
 *  collinear points:
 *    1. Think of p as the origin.
 *    2. For each other point q, find the slope it makes with p.
 *    3. Sort the other points by the slope they make with p.
 *    4. Check whether any 3 or more ADJACENT points in the sorted order
 *       have equal slopes with p. If so, those points together with p
 *       are collinear.
 *  Repeat for every point p.
 *
 *  REQUIREMENTS
 *  - Include each MAXIMAL line segment exactly once. If 5 points are on a
 *    segment in the order p -> q -> r -> s -> t, include either p -> t or
 *    t -> p (but not both), and do not include sub-segments such as p -> s
 *    or q -> t.
 *  - Unlike BruteCollinearPoints, the input MAY contain 5 or more
 *    collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data (return a copy).
 *
 *  PERFORMANCE
 *  - Time proportional to n^2 log n in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  HINT: Arrays.sort() is STABLE for arrays of objects. If you sort the
 *  points by natural order (compareTo) first, and then by slope, the points
 *  with equal slopes stay in natural order. That makes it easy to find a
 *  segment's endpoints and to avoid adding the same segment more than once.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class FastCollinearPoints {

    ArrayList<LineSegment> lines;

    /**
     * Finds all maximal line segments containing 4 or more points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    public FastCollinearPoints(Point[] points) {
        if (points == null) throw new IllegalArgumentException("array is null");
        for (int i = 0; i < points.length; ++i)
            if (points[i] == null) throw new IllegalArgumentException("an element is null");

        Point[] pointsSorted = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsSorted);

        int n = pointsSorted.length;
        for (int i = 1; i < n; ++i) {
            if (pointsSorted[i].equalTo(pointsSorted[i - 1])) throw new IllegalArgumentException("repeated element");
        }

        lines = new ArrayList<LineSegment>();
        for (int i = 0; i < n; ++i) {
            if (n < 2) break;
            Point p = pointsSorted[i];
            Point[] pSlopeSorted = Arrays.copyOf(pointsSorted, n);
            Arrays.sort(pSlopeSorted, p.slopeOrder());

            double prev = p.slopeTo(pSlopeSorted[1]);
            int left = 1;
            while (left < n-1) {
                int right = left + 1;
                double slope = p.slopeTo(pSlopeSorted[left]);

                while (right < n && slope == p.slopeTo(pSlopeSorted[right])) {
                    ++right;
                }

                if (right - left >= 3 && p.compareTo(pSlopeSorted[left]) < 0) {
                    lines.add(new LineSegment(p, pSlopeSorted[right-1]));
                }

                left = right;
            }



        }
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        return lines.size();
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        int size = numberOfSegments();
        LineSegment[] out = new LineSegment[size];

        for (int i = 0; i < size; ++i) out[i] = lines.get(i);
        return out;
    }
}
