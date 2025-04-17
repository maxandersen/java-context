package org.codejive.twinkle.tui.terminal;

import org.codejive.twinkle.core.components.Size;

public interface Resizeable {
    void onResize(Size newSize);
}
