import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Contact {
    private String name;
    private String cellphone;
    private final String createdAt;

    public Contact(String name, String cellphone){
        this.name = name;
        this.cellphone = cellphone;
        this.createdAt = this.generateCreatedAt();
    }

    public String generateCreatedAt() {
        LocalDateTime myDateObj = LocalDateTime.now();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return myDateObj.format(myFormatObj);
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getCellphone() {
        return cellphone;
    }

    public String getName() {
        return name;
    }

    public void setCellphone(String cellphone) {
        this.cellphone = cellphone;
    }

    public void setName(String name) {
            this.name = name;
    }
}
