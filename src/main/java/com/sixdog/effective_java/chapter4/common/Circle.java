package com.sixdog.effective_java.chapter4.common;

/**
 * @author sixdog
 * @since 2021/12/8
 */
public class Circle extends GoodFigure {

    final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * (radius * radius);
    }
}