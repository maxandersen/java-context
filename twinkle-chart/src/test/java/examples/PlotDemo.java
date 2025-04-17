package examples;

import org.codejive.twinkle.components.graphs.plot.Plot;
import org.codejive.twinkle.core.components.Panel;

public class PlotDemo {
    public static void main(String[] args) {
        Panel pnl = Panel.of(40, 20);
        Plot p = Plot.of(pnl);
        // plot a sine wave
        for (int x = 0; x < 80; x++) {
            double radians = (x / 80.0) * 4 * Math.PI;
            double sineValue = Math.sin(radians);
            // scale to panel height
            int y = (int) ((sineValue + 1) / 2 * (pnl.size().height() - 1));
            p.plot(x, y);
        }
        System.out.println(pnl.toString());
    }
}
