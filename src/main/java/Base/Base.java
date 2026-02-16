package Base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Base {

    public static WebDriver WD;
    public static Properties prop = new Properties();

    public static void launchBrowser(){
        WebDriverManager.chromedriver().setup();
        WD=new ChromeDriver();
        WD.manage().window().maximize();
        WD.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(80));
   // return WD;
    }
    public static void Wait(){
        WD.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public  Base(){
        File file= new File("src\\main\\java\\Properties\\config.properties");
        try {
            FileInputStream fis= new FileInputStream(file);
            prop.load(fis);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
