public abstract class Shape implements Drawable {
    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString() {
        return "Shape[color=" + shapeColor + ", area=" + calcArea() + "]";
    }

    @Override
    public void draw() {
        System.out.println("Drawing " + this.toString());
    }

    public String getColor() {
        return shapeColor;
    }
}

