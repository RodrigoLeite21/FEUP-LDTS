package com.tg04.alienfreeway.viewer.menu;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.viewer.Viewer;

import java.io.IOException;

public interface MenuViewer {
    void drawElements(GUI gui) throws IOException; // This remains abstract for implementing classes
}
