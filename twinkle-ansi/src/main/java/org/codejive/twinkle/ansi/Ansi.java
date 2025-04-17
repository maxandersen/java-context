package org.codejive.twinkle.ansi;

public class Ansi {
    public static final char ESC = 27;

    public static final String CSI = ESC + "["; // Control Sequence Introducer

    public static final String RESET = CSI + "0m"; // Reset all attributes

    public static final String BOLD = CSI + "1m"; // Bold text
    public static final String FAINT = CSI + "2m"; // Faint/dim text
    public static final String ITALICIZED = CSI + "3m"; // Italic text
    public static final String UNDERLINED = CSI + "4m"; // Underlined text
    public static final String BLINK = CSI + "5m"; // Blinking text
    public static final String INVERSE = CSI + "7m"; // Reversed foreground
    public static final String INVISIBLE = CSI + "8m"; // Invisible text
    public static final String CROSSEDOUT = CSI + "9m"; // Strike-through
    public static final String DOUBLEUNDERLINE = CSI + "21m"; // Double underline
    public static final String NORMAL = CSI + "22m"; // Normal intensity
    public static final String NOTITALICIZED = CSI + "23m"; // Not italic
    public static final String NOTUNDERLINED = CSI + "24m"; // Not underlined
    public static final String STEADY = CSI + "25m"; // Not blinking
    public static final String POSITIVE = CSI + "27m"; // Positive image
    public static final String VISIBLE = CSI + "28m"; // Visible text
    public static final String NOTCROSSEDOUT = CSI + "29m"; // Not strike-through

    public static final String DEFAULT_FOREGROUND = CSI + "39m";
    public static final String DEFAULT_BACKGROUND = CSI + "49m";

    public static final int IDX_BLACK = 0;
    public static final int IDX_RED = 1;
    public static final int IDX_GREEN = 2;
    public static final int IDX_YELLOW = 3;
    public static final int IDX_BLUE = 4;
    public static final int IDX_MAGENTA = 5;
    public static final int IDX_CYAN = 6;
    public static final int IDX_WHITE = 7;

    public static final String BLACK = foreground(IDX_BLACK);
    public static final String RED = foreground(IDX_RED);
    public static final String GREEN = foreground(IDX_GREEN);
    public static final String YELLOW = foreground(IDX_YELLOW);
    public static final String BLUE = foreground(IDX_BLUE);
    public static final String MAGENTA = foreground(IDX_MAGENTA);
    public static final String CYAN = foreground(IDX_CYAN);
    public static final String WHITE = foreground(IDX_WHITE);

    public static final String BG_BLACK = background(IDX_BLACK);
    public static final String BG_RED = background(IDX_RED);
    public static final String BG_GREEN = background(IDX_GREEN);
    public static final String BG_YELLOW = background(IDX_YELLOW);
    public static final String BG_BLUE = background(IDX_BLUE);
    public static final String BG_MAGENTA = background(IDX_MAGENTA);
    public static final String BG_CYAN = background(IDX_CYAN);
    public static final String BG_WHITE = background(IDX_WHITE);

    public static final int FOREGROUND_BASE = 30;
    public static final int FOREGROUND_DARK_BASE = 60;
    public static final int FOREGROUND_BRIGHT_BASE = 90;
    public static final int BACKGROUND_BASE = 40;
    public static final int BACKGROUND_DARK_BASE = 70;
    public static final int BACKGROUND_BRIGHT_BASE = 100;

    public static final int FOREGROUND_COLORS = 38;
    public static final int BACKGROUND_COLORS = 48;
    public static final int COLORS_RGB = 2;
    public static final int COLORS_INDEXED = 5;

    public static String foreground(int index) {
        return CSI + (FOREGROUND_BASE + index) + "m";
    }

    public static String foregroundDark(int index) {
        return CSI + (FOREGROUND_DARK_BASE + index) + "m";
    }

    public static String foregroundBright(int index) {
        return CSI + (FOREGROUND_BRIGHT_BASE + index) + "m";
    }

    public static String background(int index) {
        return CSI + (BACKGROUND_BASE + index) + "m";
    }

    public static String backgroundDark(int index) {
        return CSI + (BACKGROUND_DARK_BASE + index) + "m";
    }

    public static String backgroundBright(int index) {
        return CSI + (BACKGROUND_BRIGHT_BASE + index) + "m";
    }

    public static String foregroundIndexed(int index) {
        return CSI + FOREGROUND_COLORS + ":" + COLORS_INDEXED + ":" + index + "m";
    }

    public static String foregroundRgb(int r, int g, int b) {
        return CSI + FOREGROUND_COLORS + ":" + COLORS_RGB + ":" + r + ":" + g + ":" + b + "m";
    }

    public static String backgroundIndexed(int index) {
        return CSI + BACKGROUND_COLORS + ":" + COLORS_INDEXED + ":" + index + "m";
    }

    public static String backgroundRgb(int r, int g, int b) {
        return CSI + BACKGROUND_COLORS + ":" + COLORS_RGB + ":" + r + ":" + g + ":" + b + "m";
    }

    private Ansi() {}
}
