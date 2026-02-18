import controller.Controller;
import model.Model;
import processing.core.PApplet;
import view.View;

public class Main {
    public static void main(String[] args) {

        Model model = new Model();
        Controller controller = new Controller();
        View view = new View();

        controller.setModel(model);
        controller.setView(view);
        view.setController(controller);

        PApplet.runSketch(new String[]{"View"},view);
    }
    
}