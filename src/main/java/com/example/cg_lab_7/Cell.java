package com.example.cg_lab_7;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Cell {
    private Rectangle icell;
    private Color color;

    public Cell(double x, double y, double size) {
        icell = new Rectangle(x, y, size, size);
        icell.setStroke(Color.LIGHTGRAY); // Слабкий контур сітки
        icell.setStrokeWidth(0.5);
        setColor(Color.WHITE); // Початковий колір
    }

    public void addToGroup(Group group) {
        group.getChildren().add(icell);
    }

    public void setColor(Color newColor){
        this.color = newColor;
        icell.setFill(newColor);
    }

    public Color getColor() {
        return this.color;
    }
}