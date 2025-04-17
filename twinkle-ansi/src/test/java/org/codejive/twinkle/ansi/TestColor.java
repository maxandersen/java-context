package org.codejive.twinkle.ansi;

import static org.assertj.core.api.Assertions.*;
import static org.codejive.twinkle.ansi.Ansi.*;

import org.codejive.twinkle.ansi.Color.*;
import org.junit.jupiter.api.Test;

public class TestColor {

    @Test
    public void testDefaultColorCodes() {
        assertThat(Color.DEFAULT.toAnsiFg()).isEqualTo(Ansi.DEFAULT_FOREGROUND);
        assertThat(Color.DEFAULT.toAnsiBg()).isEqualTo(Ansi.DEFAULT_BACKGROUND);
    }

    @Test
    public void testBasicColorCodes() {
        // Basic foreground colors
        assertThat(BasicColor.BLACK.toAnsiFg()).isEqualTo(Ansi.BLACK);
        assertThat(BasicColor.RED.toAnsiFg()).isEqualTo(Ansi.RED);
        assertThat(BasicColor.GREEN.toAnsiFg()).isEqualTo(Ansi.GREEN);
        assertThat(BasicColor.YELLOW.toAnsiFg()).isEqualTo(Ansi.YELLOW);
        assertThat(BasicColor.BLUE.toAnsiFg()).isEqualTo(Ansi.BLUE);
        assertThat(BasicColor.MAGENTA.toAnsiFg()).isEqualTo(Ansi.MAGENTA);
        assertThat(BasicColor.CYAN.toAnsiFg()).isEqualTo(Ansi.CYAN);
        assertThat(BasicColor.WHITE.toAnsiFg()).isEqualTo(Ansi.WHITE);

        // Basic foreground colors - dark variants
        assertThat(BasicColor.BLACK.dark().toAnsiFg()).isEqualTo(Ansi.foregroundDark(IDX_BLACK));
        assertThat(BasicColor.RED.dark().toAnsiFg()).isEqualTo(Ansi.foregroundDark(Ansi.IDX_RED));
        assertThat(BasicColor.GREEN.dark().toAnsiFg())
                .isEqualTo(Ansi.foregroundDark(Ansi.IDX_GREEN));
        assertThat(BasicColor.YELLOW.dark().toAnsiFg())
                .isEqualTo(Ansi.foregroundDark(Ansi.IDX_YELLOW));
        assertThat(BasicColor.BLUE.dark().toAnsiFg()).isEqualTo(Ansi.foregroundDark(Ansi.IDX_BLUE));
        assertThat(BasicColor.MAGENTA.dark().toAnsiFg())
                .isEqualTo(Ansi.foregroundDark(Ansi.IDX_MAGENTA));
        assertThat(BasicColor.CYAN.dark().toAnsiFg()).isEqualTo(Ansi.foregroundDark(Ansi.IDX_CYAN));
        assertThat(BasicColor.WHITE.dark().toAnsiFg())
                .isEqualTo(Ansi.foregroundDark(Ansi.IDX_WHITE));

        // Basic foreground colors - bright variants
        assertThat(BasicColor.BLACK.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(IDX_BLACK));
        assertThat(BasicColor.RED.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(Ansi.IDX_RED));
        assertThat(BasicColor.GREEN.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(Ansi.IDX_GREEN));
        assertThat(BasicColor.YELLOW.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(Ansi.IDX_YELLOW));
        assertThat(BasicColor.BLUE.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(Ansi.IDX_BLUE));
        assertThat(BasicColor.MAGENTA.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(Ansi.IDX_MAGENTA));
        assertThat(BasicColor.CYAN.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(Ansi.IDX_CYAN));
        assertThat(BasicColor.WHITE.bright().toAnsiFg())
                .isEqualTo(Ansi.foregroundBright(Ansi.IDX_WHITE));

        // Basic background colors
        assertThat(BasicColor.BLACK.toAnsiBg()).isEqualTo(Ansi.BG_BLACK);
        assertThat(BasicColor.RED.toAnsiBg()).isEqualTo(Ansi.BG_RED);
        assertThat(BasicColor.GREEN.toAnsiBg()).isEqualTo(Ansi.BG_GREEN);
        assertThat(BasicColor.YELLOW.toAnsiBg()).isEqualTo(Ansi.BG_YELLOW);
        assertThat(BasicColor.BLUE.toAnsiBg()).isEqualTo(Ansi.BG_BLUE);
        assertThat(BasicColor.MAGENTA.toAnsiBg()).isEqualTo(Ansi.BG_MAGENTA);
        assertThat(BasicColor.CYAN.toAnsiBg()).isEqualTo(Ansi.BG_CYAN);
        assertThat(BasicColor.WHITE.toAnsiBg()).isEqualTo(Ansi.BG_WHITE);

        // Basic background colors - dark variants
        assertThat(BasicColor.BLACK.dark().toAnsiBg()).isEqualTo(Ansi.backgroundDark(IDX_BLACK));
        assertThat(BasicColor.RED.dark().toAnsiBg()).isEqualTo(Ansi.backgroundDark(Ansi.IDX_RED));
        assertThat(BasicColor.GREEN.dark().toAnsiBg())
                .isEqualTo(Ansi.backgroundDark(Ansi.IDX_GREEN));
        assertThat(BasicColor.YELLOW.dark().toAnsiBg())
                .isEqualTo(Ansi.backgroundDark(Ansi.IDX_YELLOW));
        assertThat(BasicColor.BLUE.dark().toAnsiBg()).isEqualTo(Ansi.backgroundDark(Ansi.IDX_BLUE));
        assertThat(BasicColor.MAGENTA.dark().toAnsiBg())
                .isEqualTo(Ansi.backgroundDark(Ansi.IDX_MAGENTA));
        assertThat(BasicColor.CYAN.dark().toAnsiBg()).isEqualTo(Ansi.backgroundDark(Ansi.IDX_CYAN));
        assertThat(BasicColor.WHITE.dark().toAnsiBg())
                .isEqualTo(Ansi.backgroundDark(Ansi.IDX_WHITE));

        // Basic background colors - bright variants
        assertThat(BasicColor.BLACK.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(IDX_BLACK));
        assertThat(BasicColor.RED.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(Ansi.IDX_RED));
        assertThat(BasicColor.GREEN.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(Ansi.IDX_GREEN));
        assertThat(BasicColor.YELLOW.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(Ansi.IDX_YELLOW));
        assertThat(BasicColor.BLUE.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(Ansi.IDX_BLUE));
        assertThat(BasicColor.MAGENTA.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(Ansi.IDX_MAGENTA));
        assertThat(BasicColor.CYAN.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(Ansi.IDX_CYAN));
        assertThat(BasicColor.WHITE.bright().toAnsiBg())
                .isEqualTo(Ansi.backgroundBright(Ansi.IDX_WHITE));
    }

    @Test
    public void testIndexedColorCodes() {
        IndexedColor color = IndexedColor.of(0);
        assertThat(color.toAnsiFg()).isEqualTo(Ansi.foregroundIndexed(0));
        assertThat(color.toAnsiBg()).isEqualTo(Ansi.backgroundIndexed(0));
        color = IndexedColor.of(128);
        assertThat(color.toAnsiFg()).isEqualTo(Ansi.foregroundIndexed(128));
        assertThat(color.toAnsiBg()).isEqualTo(Ansi.backgroundIndexed(128));
        color = IndexedColor.of(255);
        assertThat(color.toAnsiFg()).isEqualTo(Ansi.foregroundIndexed(255));
        assertThat(color.toAnsiBg()).isEqualTo(Ansi.backgroundIndexed(255));
    }

    @Test
    public void testIndexedColorCodesUnderflow() {
        assertThatThrownBy(
                        () -> {
                            IndexedColor.of(-1);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Color index must be between 0 and 255, got: -1");
    }

    @Test
    public void testIndexedColorCodesOverflow() {
        assertThatThrownBy(
                        () -> {
                            IndexedColor.of(256);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Color index must be between 0 and 255, got: 256");
    }

    @Test
    public void testRgbColorCodes() {
        RgbColor color = RgbColor.of(0, 0, 0);
        assertThat(color.toAnsiFg()).isEqualTo(Ansi.foregroundRgb(0, 0, 0));
        assertThat(color.toAnsiBg()).isEqualTo(Ansi.backgroundRgb(0, 0, 0));
        color = RgbColor.of(128, 64, 32);
        assertThat(color.toAnsiFg()).isEqualTo(Ansi.foregroundRgb(128, 64, 32));
        assertThat(color.toAnsiBg()).isEqualTo(Ansi.backgroundRgb(128, 64, 32));
        color = RgbColor.of(255, 255, 255);
        assertThat(color.toAnsiFg()).isEqualTo(Ansi.foregroundRgb(255, 255, 255));
        assertThat(color.toAnsiBg()).isEqualTo(Ansi.backgroundRgb(255, 255, 255));
    }

    @Test
    public void testRgbColorCodesUnderflow() {
        assertThatThrownBy(
                        () -> {
                            RgbColor.of(-1, 0, 0);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("RGB values must be between 0 and 255, got: -1, 0, 0");
        assertThatThrownBy(
                        () -> {
                            RgbColor.of(0, -1, 0);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("RGB values must be between 0 and 255, got: 0, -1, 0");
        assertThatThrownBy(
                        () -> {
                            RgbColor.of(0, 0, -1);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("RGB values must be between 0 and 255, got: 0, 0, -1");
    }

    @Test
    public void testRgbColorCodesOverflow() {
        assertThatThrownBy(
                        () -> {
                            RgbColor.of(256, 0, 0);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("RGB values must be between 0 and 255, got: 256, 0, 0");
        assertThatThrownBy(
                        () -> {
                            RgbColor.of(0, 256, 0);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("RGB values must be between 0 and 255, got: 0, 256, 0");
        assertThatThrownBy(
                        () -> {
                            RgbColor.of(0, 0, 256);
                        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("RGB values must be between 0 and 255, got: 0, 0, 256");
    }

    @Test
    public void testBasicColorCodesByIndex() {
        assertThat(BasicColor.byIndex(IDX_BLACK)).isEqualTo(BasicColor.BLACK);
        assertThat(BasicColor.byIndex(IDX_RED)).isEqualTo(BasicColor.RED);
        assertThat(BasicColor.byIndex(IDX_GREEN)).isEqualTo(BasicColor.GREEN);
        assertThat(BasicColor.byIndex(IDX_YELLOW)).isEqualTo(BasicColor.YELLOW);
        assertThat(BasicColor.byIndex(IDX_BLUE)).isEqualTo(BasicColor.BLUE);
        assertThat(BasicColor.byIndex(IDX_MAGENTA)).isEqualTo(BasicColor.MAGENTA);
        assertThat(BasicColor.byIndex(IDX_CYAN)).isEqualTo(BasicColor.CYAN);
        assertThat(BasicColor.byIndex(IDX_WHITE)).isEqualTo(BasicColor.WHITE);
    }

    @Test
    public void testBasicColorCodesByIndexNormal() {
        assertThat(BasicColor.byIndex(IDX_BLACK, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.BLACK);
        assertThat(BasicColor.byIndex(IDX_RED, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.RED);
        assertThat(BasicColor.byIndex(IDX_GREEN, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.GREEN);
        assertThat(BasicColor.byIndex(IDX_YELLOW, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.YELLOW);
        assertThat(BasicColor.byIndex(IDX_BLUE, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.BLUE);
        assertThat(BasicColor.byIndex(IDX_MAGENTA, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.MAGENTA);
        assertThat(BasicColor.byIndex(IDX_CYAN, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.CYAN);
        assertThat(BasicColor.byIndex(IDX_WHITE, BasicColor.Intensity.normal))
                .isEqualTo(BasicColor.WHITE);
    }

    @Test
    public void testBasicColorCodesByIndexDark() {
        assertThat(BasicColor.byIndex(IDX_BLACK, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_BLACK);
        assertThat(BasicColor.byIndex(IDX_RED, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_RED);
        assertThat(BasicColor.byIndex(IDX_GREEN, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_GREEN);
        assertThat(BasicColor.byIndex(IDX_YELLOW, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_YELLOW);
        assertThat(BasicColor.byIndex(IDX_BLUE, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_BLUE);
        assertThat(BasicColor.byIndex(IDX_MAGENTA, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_MAGENTA);
        assertThat(BasicColor.byIndex(IDX_CYAN, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_CYAN);
        assertThat(BasicColor.byIndex(IDX_WHITE, BasicColor.Intensity.dark))
                .isEqualTo(BasicColor.DARK_WHITE);
    }

    @Test
    public void testBasicColorCodesByIndexBright() {
        assertThat(BasicColor.byIndex(IDX_BLACK, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_BLACK);
        assertThat(BasicColor.byIndex(IDX_RED, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_RED);
        assertThat(BasicColor.byIndex(IDX_GREEN, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_GREEN);
        assertThat(BasicColor.byIndex(IDX_YELLOW, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_YELLOW);
        assertThat(BasicColor.byIndex(IDX_BLUE, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_BLUE);
        assertThat(BasicColor.byIndex(IDX_MAGENTA, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_MAGENTA);
        assertThat(BasicColor.byIndex(IDX_CYAN, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_CYAN);
        assertThat(BasicColor.byIndex(IDX_WHITE, BasicColor.Intensity.bright))
                .isEqualTo(BasicColor.BRIGHT_WHITE);
    }
}
