public class ShapeView {
    public void printTotalArea(double area) {
        System.out.println("Сумарна площа всiх фiгур: " + area);
    }

    public void printTotalAreaByType(double 
        area, String typeName) {
        System.out.println("Сумарна площа фiгур типу " + typeName + ": " + area);
    }

    public void displayShapes(Shape[] 
        shapes) {
        for (Shape s : shapes) {
            s.draw();
        }
    }
}

