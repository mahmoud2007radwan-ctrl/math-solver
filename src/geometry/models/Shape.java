
package geometry.models;

public abstract class Shape {

    private final String name;

    protected Shape(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Shape name cannot be empty."
            );
        }

        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void validate();

    @Override
    public String toString() {
        return "Shape: " + name;
    }
}
