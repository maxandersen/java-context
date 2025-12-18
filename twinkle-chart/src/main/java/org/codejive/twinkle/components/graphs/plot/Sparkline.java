package org.codejive.twinkle.components.graphs.plot;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import org.codejive.twinkle.ansi.Style;
import org.codejive.twinkle.core.component.Canvas;
import org.codejive.twinkle.core.component.Component;
import org.codejive.twinkle.core.component.Panel;
import org.codejive.twinkle.core.component.Size;
import org.jspecify.annotations.NonNull;

public class Sparkline implements Component {

    // width of the sparkline/the number of bockets to partition the data bin
    int width;

    static final String BARS = "▁▂▃▄▅▆▇█";

    public static Sparkline of(int width) {
        return new Sparkline(width);
    }

    public static Sparkline of(Canvas canvas) {
        return new Sparkline(Plot.of(canvas));
    }

    @Override
    public @NonNull Size size() {
        return plot.size();
    }

   

    public Sparkline width(int width) {
        this.width = width;
        return this;
    }

    public @NonNull Style currentStyle() {
        return plot.currentStyle();
    }

    public long currentStyleState() {
        return plot.currentStyleState();
    }

    public Sparkline currentStyle(Style currentStyle) {
        plot.currentStyle(currentStyle);
        return this;
    }

    public Sparkline currentStyleState(long currentStyleState) {
        plot.currentStyleState(currentStyleState);
        return this;
    }


    /**
     * Partition {@code data} into {@code numBuckets} buckets. For example, the data
     * [1, 2, 3, 4] partitioned into 2 buckets is [[1, 2], [3, 4]].
     *
     * @param <T>          the element type
     * @param data         the data to partition
     * @param numBuckets   the number of buckets to partition the data into
     * @return             a list of buckets, each a list of T
     */
    public static <T> List<List<T>> partitionIntoBuckets(List<T> data, int numBuckets) {
        List<java.util.List<T>> buckets = new java.util.ArrayList<>(numBuckets);
        if (numBuckets <= 0 || data == null || data.isEmpty()) {
            return buckets;
        }
        int dataSize = data.size();
        for (int i = 0; i < numBuckets; i++) {
            int start = (int) Math.floor(i * (dataSize / (double) numBuckets));
            int end = (int) Math.floor((i + 1) * (dataSize / (double) numBuckets));
            // Defensive: ensure start <= end, 0 <= start < dataSize, etc.
            start = Math.max(0, Math.min(start, dataSize));
            end = Math.max(start, Math.min(end, dataSize));
            List<T> partition = data.subList(start, end);
            if (!partition.isEmpty()) {
                buckets.add(new ArrayList<>(partition));
            }
        }
        return buckets;
    }

    public Sparkline plot(Function<Double, Double> func, Function<Double, Double> summaryFunc) {
        // Java implementation of the given python-style Sparkline plot logic.
        // Assumes `func`: maps x to y. `summaryFunc`: reduces a List<Double> to a Double (e.g., mean/max/min).
        // We'll create an array of values by evaluating `func` at equally spaced x coordinates.

        // Configuration: use panel's width
        int sparkWidth = this.width;

        // Decide the number of data points to plot
        int numDataPoints = sparkWidth;

        List<Double> values = new ArrayList<>(numDataPoints);
        // Evaluate func at numDataPoints equally spaced intervals from 0 to 1
        for (int i = 0; i < numDataPoints; i++) {
            double x = (double)i / (numDataPoints - 1);
            values.add(func.apply(x));
        }

        // Edge case: no data
        if (values.isEmpty()) {
            // All empty bars
            for (int i = 0; i < sparkWidth; i++) {
                plotCharAt(i, '▁');
            }
            return this;
        }

        // Edge case: one value only
        if (values.size() == 1) {
            for (int i = 0; i < sparkWidth; i++) {
                plotCharAt(i, '█');
            }
            return this;
        }

        // Compute min and max
        double minimum = values.stream().mapToDouble(Double::doubleValue).min().orElse(0.0);
        double maximum = values.stream().mapToDouble(Double::doubleValue).max().orElse(1.0);
        double extent = maximum - minimum;
        if (extent == 0) {
            extent = 1.0; // Avoid division by zero
        }

        // Partition data into buckets (one bucket per output character)
        List<List<Double>> buckets = partitionIntoBuckets(values, sparkWidth);

        for (int i = 0; i < sparkWidth; i++) {
            List<Double> partition = (i < buckets.size()) ? buckets.get(i) : new ArrayList<>();
            double partitionSummary = partition.isEmpty() ? minimum : summaryFunc.apply(partition);

            double heightRatio = (partitionSummary - minimum) / extent;
            int barIndex = (int)Math.round(heightRatio * (BARS.length() - 1));
            // Clamp barIndex
            barIndex = Math.max(0, Math.min(BARS.length() - 1, barIndex));
            char barChar = BARS.charAt(barIndex);

            plotCharAt(i, barChar);
        }

        return this;

        // Helper: plots a character at a position in the one-row panel
        // Assumes plot is a Plot with one row (height=1)
        // Style can be controlled as needed (not shown: coloring/blending)
        // This is a simple plotting function using Plot API:
        // (define method or lambda inside class)
        // private void plotCharAt(int i, char ch) {
        //     plot.plot(i * 2, 0); // Each char occupies a double width slot
        //     plot.canvas().setChar(i, 0, ch);
        // }
    }

    @Override
    public void render() {
        plot.render();
    }

    public static void main(String[] args) {
        Panel pnl = Panel.of(40, 1);
        Sparkline p = Sparkline.of(pnl).ranges(-2 * Math.PI, 2 * Math.PI, -1.0, 1.0);
        // plot a sine wave
        p.plot(x -> Math.random());
        System.out.println(pnl.toString());
    }
}
