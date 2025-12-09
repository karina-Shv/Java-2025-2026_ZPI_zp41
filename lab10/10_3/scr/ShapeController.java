public class ShapeController {
    private ShapeModel model;
    private ShapeView view;

    public ShapeController(ShapeModel model, ShapeView view) {
        this.model = model;
        this.view = view;
    }

    public void showAllShapes() {
        view.displayShapes(model.getShapes());
    }

    public void showTotalArea() {
        view.printTotalArea(model.totalArea());
    }

    public void showTotalAreaByType(Class<? extends Shape> type) {
        view.printTotalAreaByType(model.totalAreaByType(type), type.getSimpleName());
    }

    public void sortShapesByArea() {
        model.sortByArea();
    }

    public void sortShapesByColor() {
        model.sortByColor();
    }
}

