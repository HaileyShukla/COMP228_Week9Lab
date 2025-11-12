module Week9_LabWork_HaileyShukla {
	requires javafx.controls;     
    requires javafx.graphics;      
    requires java.sql;           

    exports application;           
    opens application to javafx.graphics, javafx.fxml;
}
