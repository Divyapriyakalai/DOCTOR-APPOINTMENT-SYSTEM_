import controller.AppointmentController;
import server.AppointmentServer;

/**
 * Starts the HTTP server and keeps the backend running.
 */
public class Main {

    public static void main(String[] args) {
        try {
            AppointmentController controller = new AppointmentController();
            AppointmentServer server = new AppointmentServer(controller);
            server.start(8000);
            System.out.println("Server running at http://localhost:8000");
            System.out.println("Press Ctrl+C to stop.");
        } catch (Exception e) {
            System.err.println("Failed to start server: " + e.getMessage());
        }
    }
}

