public class ShapeView {
    public void printTotalArea(double area) {
        System.out.println("Сумарна площа всіх фігур: " + area);
    }

    public void printTotalAreaByType(double area, String typeName) {
        System.out.println("Сумарна площа фігур типу " + typeName + ": " + area);
    }

    public void displayShapes(Shape[] shapes) {
        for (Shape s : shapes) {
            s.draw();
        }
    }
}

