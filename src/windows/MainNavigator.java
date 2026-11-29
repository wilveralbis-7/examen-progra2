package windows;

public class MainNavigator {
    private LoginWindow loginWindow;
    private GradesWindow gradesWindow;

    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        if (gradesWindow != null) {
            gradesWindow.dispose();
            gradesWindow = null;
        }
        loginWindow = new LoginWindow(this);
    }

    public void showGrades() {
        if (loginWindow != null) {
            loginWindow.dispose();
            loginWindow = null;
        }
        gradesWindow = new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // En Java, usar == en String compara referencias de memoria (si dos objetos
        // String tienen el mismo texto pero distintas instancias, == devuelve false).
        // Se debe usar .equals(...) para comparar el contenido del texto de forma segura.
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}