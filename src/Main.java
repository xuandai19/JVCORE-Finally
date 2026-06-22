import presentation.AuthView;
import presentation.MainView;
import model.Customer;
import utils.DatabaseConnection;
import utils.PasswordUtil;

public class Main {
    public static void main(String[] args) {
        if (!DatabaseConnection.testConnection()) {
            System.err.println("Không thể kết nối đến cơ sở dữ liệu. Ứng dụng sẽ thoát.");
            return;
        }
        System.out.println("Kết nối database thành công!");

        AuthView authView = new AuthView();
        MainView mainView = new MainView();

        while (true) {
            Customer admin = authView.showLoginMenu();
            if (admin != null) {
                mainView.showMainMenu(admin);
            }
        }

        //System.out.println(PasswordUtil.hashPassword("admin123"));
    }
}