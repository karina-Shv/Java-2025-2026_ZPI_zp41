import java.io.UnsupportedEncodingException;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {

        Shape[] shapes = new Shape[10];
        Random rand = new Random();
        String[] colors = {"Червоний", "Синiй", "Зелений", "Жовтий"};

        for (int i = 0; i < shapes.length; i++) {
            int type = rand.nextInt(3);
            String color = colors[rand.nextInt(colors.length)];
            switch (type) {
                case 0:
                    shapes[i] = new Rectangle(color, rand.nextInt(10) + 1, rand.nextInt(10) + 1);
                    break;
                case 1:
                    shapes[i] = new Circle(color, rand.nextInt(5) + 1);
                    break;
                case 2:
                    shapes[i] = new Triangle(color, rand.nextInt(10) + 1, rand.nextInt(10) + 1);
                    break;
            }
        }

        ShapeModel model = new ShapeModel(shapes);
        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(model, view);

        System.out.println("Всi фiгури:");
        controller.showAllShapes();

        System.out.println("\nСумарна площа всiх фiгур:");
        controller.showTotalArea();

        System.out.println("\nСумарна площа прямокутникiв:");
        controller.showTotalAreaByType(Rectangle.class);

        System.out.println("\nСортування за площею:");
        controller.sortShapesByArea();
        controller.showAllShapes();

        System.out.println("\nСортування за кольором:");
        controller.sortShapesByColor();
        controller.showAllShapes();
    }
}
