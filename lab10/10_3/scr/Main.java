import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        try {
            logger.setUseParentHandlers(false);
            logger.setLevel(Level.ALL);

            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.INFO);
            consoleHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(consoleHandler);

            FileHandler fileHandler = new FileHandler("shapes.log", true);
            fileHandler.setLevel(Level.WARNING);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

        } catch (Exception e) {
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("Оберiть мову / Choose language:");
        System.out.println("1. Українська");
        System.out.println("2. English");
        System.out.print("Ваш вибiр: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        Locale locale;
        switch (choice) {
            case 2 -> locale = Locale.forLanguageTag("en");
            default -> locale = Locale.forLanguageTag("ua");
        }

        ResourceBundle bundle = ResourceBundle.getBundle("location.messages", locale);

        Shape[] shapes = new Shape[10];
        Random rand = new Random();
        String[] colors = {"Red", "Blue", "Green", "Yellow"};

        logger.info(bundle.getString("log.startShapes"));

        for (int i = 0; i < shapes.length; i++) {
            int type = rand.nextInt(3);
            String color = colors[rand.nextInt(colors.length)];

            try {
                if (i == 5) {
                    throw new RuntimeException(bundle.getString("log.artificialError") + i);
                }

                switch (type) {
                    case 0 -> {
                        shapes[i] = new Rectangle(color, rand.nextInt(10) + 1, rand.nextInt(10) + 1);
                        logger.fine(bundle.getString("log.createdRectangle") + shapes[i]);
                    }
                    case 1 -> {
                        shapes[i] = new Circle(color, rand.nextInt(5) + 1);
                        logger.fine(bundle.getString("log.createdCircle") + shapes[i]);
                    }
                    case 2 -> {
                        shapes[i] = new Triangle(color, rand.nextInt(10) + 1, rand.nextInt(10) + 1);
                        logger.fine(bundle.getString("log.createdTriangle") + shapes[i]);
                    }
                }
            } catch (Exception e) {
                logger.log(Level.WARNING, bundle.getString("log.creationError") + e.getMessage(), e);
            }
        }

        ShapeModel model = new ShapeModel(shapes);
        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(model, view);

        try {
            System.out.println(bundle.getString("msg.allShapes"));
            controller.showAllShapes();

            System.out.println("\n" + bundle.getString("msg.totalArea"));
            controller.showTotalArea();

            System.out.println("\n" + bundle.getString("msg.totalRectangleArea"));
            controller.showTotalAreaByType(Rectangle.class);

            System.out.println("\n" + bundle.getString("msg.sortByArea"));
            controller.sortShapesByArea();
            controller.showAllShapes();

            System.out.println("\n" + bundle.getString("msg.sortByColor"));
            controller.sortShapesByColor();
            controller.showAllShapes();
        } catch (Exception e) {
            logger.log(Level.SEVERE, bundle.getString("log.processingError"), e);
        }

        logger.info(bundle.getString("log.programEnd"));
        scanner.close();
    }
}
