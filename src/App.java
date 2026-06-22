import epn.sistema.ControllerSystem;

public class App {
    public static void main(String[] args) throws Exception {
        ControllerSystem controlerSystem = new ControllerSystem();
        controlerSystem.encender();
        controlerSystem.apagar();
    }
}
