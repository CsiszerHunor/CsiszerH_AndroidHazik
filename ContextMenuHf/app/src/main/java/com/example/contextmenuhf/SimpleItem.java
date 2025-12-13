package com.example.contextmenuhf;

import android.graphics.Color;

public class SimpleItem {
    private String text;
    private int color;

    public SimpleItem(String text) {
        this.text = text;
        this.color = Color.BLACK;
    }

    public String getText() {
        return text;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }
}