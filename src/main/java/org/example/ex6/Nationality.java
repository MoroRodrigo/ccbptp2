package org.example.ex6;

import java.awt.*;
import java.util.Arrays;

public enum Nationality {
    DUTCH(Arrays.asList(Color.RED, Color.WHITE, Color.BLUE)),
    GERMAN(Arrays.asList(Color.BLACK, Color.RED, Color.YELLOW)),
    BELGIAN(Arrays.asList(Color.BLACK, Color.YELLOW, Color.RED)),
    FRENCH(Arrays.asList(Color.BLUE, Color.WHITE, Color.RED)),
    ITALIAN(Arrays.asList(Color.GREEN, Color.WHITE, Color.RED)),
    UNCLASSIFIED(Arrays.asList(Color.GRAY));

    private final List<Color> colors;

    Nationality(List<Color> colors) {
        this.colors = colors;
    }

    public List<Color> getColors() {
        return colors;
    }
}

