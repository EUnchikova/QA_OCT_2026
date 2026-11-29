package org.prog.session7.object;

import java.util.Objects;

public class Apple {
    public String color;
    public String model;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Apple apple = (Apple) o;
        return Objects.equals(color, apple.color) && Objects.equals(model, apple.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, model);
    }
}
