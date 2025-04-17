package org.codejive.twinkle.components.graphs.plot;

import org.codejive.twinkle.ansi.Style;
import org.codejive.twinkle.core.components.Canvas;
import org.codejive.twinkle.core.components.Panel;
import org.codejive.twinkle.core.components.Size;

public class Plot {
    private final Canvas canvas;
    private Origin origin;
    private int cOrgX;
    private int cOrgY;

    public enum Origin {
        N,
        S,
        E,
        W,
        NE,
        NW,
        SE,
        SW,
        CENTER
    }

    private static final char BLOCK_FULL = '\u2588';
    private static final char EMPTY = ' ';

    private static final char DOT_LOWER_LEFT = '\u2596';
    private static final char DOT_LOWER_RIGHT = '\u2597';
    private static final char DOT_UPPER_LEFT = '\u2598';
    private static final char DOT_UPPER_RIGHT = '\u259d';

    private static final char DOTS_TL_BR = '\u259a';
    private static final char DOTS_BL_TR = '\u259e';

    private static final char BLOCK_LEFT_HALF = '\u258c'; // full, left half
    private static final char BLOCK_RIGHT_HALF = '\u2590'; // full, right half
    private static final char BLOCK_TOP_HALF = '\u2580'; // full, top half
    private static final char BLOCK_BOTTOM_HALF = '\u2584'; // full, bottom half

    private static final char HOLE_LOWER_LEFT = '\u259c';
    private static final char HOLE_LOWER_RIGHT = '\u259b';
    private static final char HOLE_UPPER_LEFT = '\u259f';
    private static final char HOLE_UPPER_RIGHT = '\u2599';

    private static final char[] ALL_DOTS = {
        EMPTY, DOT_LOWER_LEFT, DOT_LOWER_RIGHT, BLOCK_BOTTOM_HALF,
        DOT_UPPER_LEFT, BLOCK_LEFT_HALF, DOTS_TL_BR, HOLE_UPPER_RIGHT,
        DOT_UPPER_RIGHT, DOTS_BL_TR, BLOCK_RIGHT_HALF, HOLE_UPPER_LEFT,
        BLOCK_TOP_HALF, HOLE_LOWER_RIGHT, HOLE_LOWER_LEFT, BLOCK_FULL
    };

    private static final char[] SINGLE_DOTS = {
        DOT_LOWER_LEFT, DOT_LOWER_RIGHT, DOT_UPPER_LEFT, DOT_UPPER_RIGHT
    };

    private static final int dotIndex[] = {1, 2, 4, 7, 6, 13, 14, 8, 9, 11};

    public static Plot of(Size size) {
        return new Plot(size);
    }

    public static Plot of(Canvas canvas) {
        return new Plot(canvas);
    }

    public Plot(Size size) {
        this.canvas = Panel.of(size);
        origin(Origin.SW);
    }

    public Plot(Canvas canvas) {
        this.canvas = canvas;
        origin(Origin.SW);
    }

    public Origin origin() {
        return origin;
    }

    public Plot origin(Origin origin) {
        this.origin = origin;
        switch (origin) {
            case N:
                this.cOrgX = canvas.size().width() / 2;
                this.cOrgY = 0;
                break;
            case S:
                this.cOrgX = canvas.size().width() / 2;
                this.cOrgY = canvas.size().height() - 1;
                break;
            case E:
                this.cOrgX = canvas.size().width() - 1;
                this.cOrgY = canvas.size().height() / 2;
                break;
            case W:
                this.cOrgX = 0;
                this.cOrgY = canvas.size().height() / 2;
                break;
            case NE:
                this.cOrgX = canvas.size().width() - 1;
                this.cOrgY = 0;
                break;
            case NW:
                this.cOrgX = 0;
                this.cOrgY = 0;
                break;
            case SE:
                this.cOrgX = canvas.size().width() - 1;
                this.cOrgY = canvas.size().height() - 1;
                break;
            case SW:
                this.cOrgX = 0;
                this.cOrgY = canvas.size().height() - 1;
                break;
            case CENTER:
                this.cOrgX = canvas.size().width() / 2;
                this.cOrgY = canvas.size().height() / 2;
                break;
        }
        return this;
    }

    public Plot plot(int x, int y) {
        int cx = cOrgX + x / 2;
        int cy = cOrgY - y / 2;
        int rx = x % 2;
        int ry = y % 2;
        char newDot = selectDot(rx, ry);
        char existingDot = canvas.charAt(cx, cy);
        char combinedDot = combineDots(existingDot, newDot);
        canvas.setCharAt(cx, cy, Style.F_UNSTYLED, combinedDot);
        return this;
    }

    public Plot unplot(int x, int y) {
        int cx = cOrgX + x / 2;
        int cy = cOrgY - y / 2;
        int rx = x % 2;
        int ry = y % 2;
        char removeDot = selectDot(rx, ry);
        char existingDot = canvas.charAt(cx, cy);
        char combinedDot = uncombineDots(existingDot, removeDot);
        canvas.setCharAt(cx, cy, Style.F_UNSTYLED, combinedDot);
        return this;
    }

    public Plot clear() {
        for (int y = 0; y < canvas.size().height(); y++) {
            for (int x = 0; x < canvas.size().width(); x++) {
                canvas.setCharAt(x, y, Style.F_UNSTYLED, ' ');
            }
        }
        return this;
    }

    private char selectDot(int rx, int ry) {
        int dotIdx = ry * 2 + rx;
        return SINGLE_DOTS[dotIdx];
    }

    private int charToDotIndex(char c) {
        if (c == '\u2584') {
            return 3;
        } else if (c == '\u258c') {
            return 5;
        } else if (c == '\u2590') {
            return 10;
        } else if (c == '\u2580') {
            return 12;
        } else if (c == '\u2588') {
            return 15;
        } else if (c >= '\u2596' && c <= '\u259f') {
            int idx = c - '\u2596';
            return dotIndex[idx];
        }
        return 0;
    }

    private char combineDots(char existing, char added) {
        int existingIdx = charToDotIndex(existing);
        int addedIdx = charToDotIndex(added);
        int combinedIdx = existingIdx | addedIdx;
        return ALL_DOTS[combinedIdx];
    }

    private char uncombineDots(char existing, char removed) {
        int existingIdx = charToDotIndex(existing);
        int removedIdx = charToDotIndex(removed);
        int combinedIdx = existingIdx & (~removedIdx);
        return ALL_DOTS[combinedIdx];
    }
}
