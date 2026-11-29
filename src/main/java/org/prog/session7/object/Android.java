package org.prog.session7.object;

import java.util.Objects;

public class Android {
    public String color;
    public String model;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Android android = (Android) o;
        return Objects.equals(color, android.color) && Objects.equals(model, android.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, model);
    }
}
