module org.uniquindio.edu.co.poo.parcial3 {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.uniquindio.edu.co.poo.parcial3.App to javafx.fxml;
    opens org.uniquindio.edu.co.poo.parcial3.ViewController to javafx.fxml;
    opens org.uniquindio.edu.co.poo.parcial3.View to javafx.fxml;


    opens org.uniquindio.edu.co.poo.parcial3.Model to javafx.base;

    exports org.uniquindio.edu.co.poo.parcial3.App;
    exports org.uniquindio.edu.co.poo.parcial3.ViewController;
    exports org.uniquindio.edu.co.poo.parcial3.Model;
}
