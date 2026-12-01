import java.util.ArrayList;
import java.util.Arrays;

/******************************************************************************
 *  BruteCollinearPoints.java                         *** STUDENT FILE ***
 *
 *  Finds every line segment that connects exactly 4 points, by examining
 *  every combination of 4 points (brute force).
 *
 *  REQUIREMENTS
 *  - For each group of 4 collinear points p, q, r, s, check whether the
 *    slopes p->q, p->r, and p->s are all equal.
 *  - Include each line segment containing 4 points exactly once.
 *    If 4 points appear on a segment in the order p -> q -> r -> s, include
 *    either p -> s or s -> p (but not both), and do not include sub-segments
 *    such as p -> r or q -> r.
 *  - You may assume the input has NO 5 or more collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data: if the caller
 *    modifies the returned array, the next call to segments() must still
 *    return the correct segments.
 *
 *  PERFORMANCE
 *  - Time proportional to n^4 in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class BruteCollinearPoints {

    // TODO: add your instance variables here
    ArrayList<LineSegment> found;

    /**
     * Finds all line segments containing 4 points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    public BruteCollinearPoints(Point[] points) throws IllegalArgumentException{
        if (points == null) throw new IllegalArgumentException("array is null");
        for (int i = 0; i < points.length; ++i)
            if (points[i] == null) throw new IllegalArgumentException("an element is null");

        Point[] pointsSorted = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsSorted);

        int n = pointsSorted.length;
        for (int i = 1; i < n; ++i) {
            if (pointsSorted[i].equalTo(pointsSorted[i - 1])) throw new IllegalArgumentException("repeated element");
        }

        found = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            for (int j = i+1; j < n; ++j) {
                double sij = pointsSorted[i].slopeTo(pointsSorted[j]);
                for (int k = j+1; k < n; ++k) {
                    if (pointsSorted[i].slopeTo(pointsSorted[k]) != sij) continue;
                    for (int l = k+1; l < n; ++l) {
                        if (pointsSorted[i].slopeTo(pointsSorted[l]) == sij) {
                            found.add(new LineSegment(pointsSorted[i], pointsSorted[l]));
                        }
                    }
                }
            }
        }
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        return found.size();
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        int size = numberOfSegments();
        LineSegment[] out = new LineSegment[size];

        for (int i = 0; i < size; ++i) out[i] = found.get(i);
        return out;
    }
}
