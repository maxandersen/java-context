package org.codejive.twinkle.core.components;

public class Component {
    private final Canvas canvas;
    private final Renderable renderable;

    public Component(Canvas canvas, Renderable renderable) {
        this.canvas = canvas;
        this.renderable = renderable;
    }

    public void render() {
        renderable.render(canvas);
    }
}
