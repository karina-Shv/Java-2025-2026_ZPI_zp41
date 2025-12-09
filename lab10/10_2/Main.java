import java.util.Random;
import java.util.logging.*;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        try {
            logger.setLevel(Level.INFO);

            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.INFO);
            consoleHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(consoleHandler);

            FileHandler fileHandler = new FileHandler("shapes.log", true);
            fileHandler.setLevel(Level.WARNING); // у файл лише WARNING і SEVERE
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

        } catch (Exception e) {
            e.printStackTrace();
        }
        Shape[] shapes = new Shape[10];
        Random rand = new Random();
        String[] colors = {"Red", "Blue", "Green", "Yellow"};

        logger.info("Початок створення фiгур");
        for (int i = 0; i < shapes.length; i++) {
            int type = rand.nextInt(3);
            String color = colors[rand.nextInt(colors.length)];
            try {
                if (i == 5) {
                    throw new RuntimeException("Штучна помилка при створеннi фiгури #" + i);
                }

                switch (type) {
                    case 0:
                        shapes[i] = new Rectangle(color, rand.nextInt(10)+1, rand.nextInt(10)+1);
                        logger.fine("Створено Rectangle: " + shapes[i]);
                        break;
                    case 1:
                        shapes[i] = new Circle(color, rand.nextInt(5)+1);
                        logger.fine("Створено Circle: " + shapes[i]);
                        break;
                    case 2:
                        shapes[i] = new Triangle(color, rand.nextInt(10)+1, rand.nextInt(10)+1);
                        logger.fine("Створено Triangle: " + shapes[i]);
                        break;
                }
            } catch (Exception ex) {
                // Запис помилки у лог
                logger.log(Level.WARNING, "Помилка при створеннi фiгури: " + ex.getMessage(), ex);
            }
        }

        ShapeModel model = new ShapeModel(shapes);
        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(model, view);

        try {
            logger.info("Вивiд всiх фiгур:");
            System.out.println("Всi фiгури:");
            controller.showAllShapes();

            logger.info("Вивiд сумарної площi всiх фiгур:");
            System.out.println("\nСумарна площа всiх фiгур:");
            controller.showTotalArea();

            logger.info("Вивiд сумарної площi прямокутникiв:");
            System.out.println("\nСумарна площа прямокутникiв:");
            controller.showTotalAreaByType(Rectangle.class);

            logger.info("Сортування за площею");
            System.out.println("\nСортування за площею:");
            controller.sortShapesByArea();
            controller.showAllShapes();

            logger.info("Сортування за кольором");
            System.out.println("\nСортування за кольором:");
            controller.sortShapesByColor();
            controller.showAllShapes();

        } catch (Exception ex) {
            logger.log(Level.SEVERE, "Помилка при обробцi фiгур", ex);
        }

        logger.info("Програма завершила роботу");
    }
}
