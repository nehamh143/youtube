package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;


public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;
        Wrappers wrapp;
        @Test
        public void testCase01(){
                
                wrapp.navigation("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(ExpectedConditions.urlContains("youtube"));
               String actualurl = driver.getCurrentUrl();
               System.out.println(actualurl);
               //go to youtube
                org.testng.Assert.assertEquals(actualurl, "https://www.youtube.com/");

                //click sidebar
                wrapp.sidebar(By.xpath("//button[@aria-label='Guide']"));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@aria-label='Guide']")));
                //scroll to about
             JavascriptExecutor js = (JavascriptExecutor) driver;

                js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

                //find and click about

                wrapp.abtButton(By.xpath("//a[@href='https://www.youtube.com/about/']"));
                
                //find about text
                wrapp.abtButton(By.xpath("//h1[contains(text(),'YouTube')]"));
               
                String actualtext = driver.findElement(By.xpath("//h1[contains(text(),'YouTube')]")).getText();
                org.testng.Assert.assertEquals(actualtext, "About YouTube");
                System.out.println(driver.getCurrentUrl());


        }
        @Test
        public void testCase02(){
                SoftAssert asserttc02 = new SoftAssert();

                wrapp.navigation("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(ExpectedConditions.urlContains("youtube"));
               String actualurl = driver.getCurrentUrl();
               System.out.println(actualurl);
               
               //click sidebar
                wrapp.sidebar(By.xpath("//button[@aria-label='Guide']"));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@aria-label='Guide']")));
                //scroll to about
             JavascriptExecutor js = (JavascriptExecutor) driver;

                js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
                //click movies

                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//yt-formatted-string[text()='Movies']")));
                wrapp.clickmovies(By.xpath("//yt-formatted-string[text()='Movies']"));

                //wait for top selling section to load
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Top selling')]")));

                 WebElement rightArrow = driver.findElement(By.xpath("(//button[@aria-label='Next'])[1]"));
                
                 //click right arrow 4 or 5 times, to get all movie cards
                 for (int i=0; i<3; i++){
                        rightArrow.click();
                 }

                //get top selling only
                 WebElement topSellingSection = driver.findElement(By.xpath("//span[contains(text(),'Top selling')]/ancestor::ytd-shelf-renderer"));

                 //get all movies under top selling
                 List <WebElement> topsellmovies = topSellingSection.findElements(By.xpath(".//ytd-grid-movie-renderer"));

                 //get last movie
                 WebElement lastmov = topsellmovies.get(topsellmovies.size()-1);
                 System.out.println(lastmov.getText());

                 //get the maturity level for last movie

                 List <WebElement> allmaturity = lastmov.findElements(By.xpath(".//div[contains(@class,'ytBadgeShapeText')]"));
                 String finalrating ="";
                 for (WebElement maturity : allmaturity){
                        String rating = maturity.getText();
                        System.out.println(rating);
                        if (rating.equals("A") || rating.equals("U") || rating.equals("U/A")){
                                finalrating = rating;
                                System.out.println("the final movie's rating is "+ finalrating);
                                break;
                        }
                 }
                 
                 
                 asserttc02.assertTrue(finalrating.equals("A")|| finalrating.equals("U")|| finalrating.equals("U/A"));
                 
                 String cattext = lastmov.getText();

                System.out.println(cattext);

                System.out.println("Movie category details : " + cattext);
                asserttc02.assertTrue(cattext.contains("Comedy")|| cattext.contains("Drama") || cattext.contains("cinema"));
                 asserttc02.assertAll();

        }
        @Test
        public void testCase03() throws InterruptedException{
                SoftAssert asserttc03 = new SoftAssert();

                wrapp.navigation("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(ExpectedConditions.urlContains("youtube"));
               String actualurl = driver.getCurrentUrl();
               System.out.println(actualurl);
               
               //click sidebar
                wrapp.sidebar(By.xpath("//button[@aria-label='Guide']"));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@aria-label='Guide']")));
                //scroll to about
             JavascriptExecutor js = (JavascriptExecutor) driver;

                js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
                //click music

                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//yt-formatted-string[contains(text(),'Music')])[1]")));
                wrapp.clickmusic(By.xpath("(//yt-formatted-string[contains(text(),'Music')])[1]"));
                Thread.sleep(5000);
                WebElement firstSection = driver.findElement(By.xpath("(//ytd-rich-shelf-renderer)[1]"));
                System.out.println(firstSection.getText());
                
              
                WebElement actualPlaylist = null;
List<WebElement> playlists = firstSection.findElements(
    By.xpath(".//*[@id='content']")
);
for(int i = playlists.size()-1; i >=0; i--){

    String txt = playlists.get(i).getText();

    if(txt.contains("songs")){
        actualPlaylist = playlists.get(i);
        System.out.println(txt);
        break;
    }
}
 String text = actualPlaylist.getText();

Pattern p = Pattern.compile("(\\d+)");

Matcher m = p.matcher(text);

int songs = 0;

        if(m.find()){
    songs = Integer.parseInt(m.group(1));
}

        System.out.println(songs);
                asserttc03.assertTrue(songs <= 60,"Playlist contains more than 50 songs");
                asserttc03.assertAll();
                        }

         @Test
        public void testCase04() throws InterruptedException {
        

                wrapp.navigation("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(ExpectedConditions.urlContains("youtube"));
               String actualurl = driver.getCurrentUrl();
               System.out.println(actualurl);
               
               //click sidebar
                wrapp.sidebar(By.xpath("//button[@aria-label='Guide']"));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@aria-label='Guide']")));
                //scroll to about
             JavascriptExecutor js = (JavascriptExecutor) driver;

                js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

                //click show more

                WebElement showmore = driver.findElement(By.xpath("//yt-formatted-string[contains(text(),'Show more')]"));
                showmore.click();

                //click news
                
                wrapp.clicknews(By.xpath("//yt-formatted-string[contains(text(),'News')]"));
                Thread.sleep(5000);

                //wait for loading news
                 WebElement latestNewsSection = driver.findElement(By.xpath("//span[contains(text(),'Latest news posts')]/ancestor::ytd-rich-shelf-renderer"));

                 // first 3 posts
    List<WebElement> posts = latestNewsSection.findElements(By.xpath(".//ytd-post-renderer"));
                int totalLikes = 0;

    for (int i = 0; i < 3; i++) {

        WebElement post = posts.get(i);

        // title
        String title = post.findElement(By.xpath(".//*[@id='author-text']")).getText();

        // body
        String body = "";
        List<WebElement> bodyElement = post.findElements(By.xpath(".//*[@id='home-content-text']"));
        System.out.println("Title : " + title);
        System.out.println("Body : " + body);




     int likes = 0;

List<WebElement> likesElement = post.findElements(By.xpath(".//span[@id='vote-count-middle']"));

        if (!bodyElement.isEmpty()) {

             body = bodyElement.get(0).getText();
              String   likesText = likesElement.get(0).getText().replaceAll("[^0-9]", "");

    if(!likesText.isEmpty()){

        likes = Integer.parseInt(likesText);
    }
        }
        System.out.println("Likes : " + likes);

        totalLikes += likes;

        System.out.println("---------------------");
    }

    System.out.println("Total Likes : " + totalLikes);
}
@Test(dataProvider = "excelData", dataProviderClass = ExcelDataProvider.class)
public void testCase05(String searchItem) throws InterruptedException  {
         wrapp.navigation("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(ExpectedConditions.urlContains("youtube"));
               String actualurl = driver.getCurrentUrl();
               System.out.println(actualurl);

              wrapp.searchVideo(searchItem);  
              long totalViews = 0;
              JavascriptExecutor js =  (JavascriptExecutor) driver;  
                while(totalViews < 100000000) {

        List<WebElement> viewsList =driver.findElements(By.xpath("//*[@id='metadata-line']/span[1]"));
                for(WebElement view : viewsList) {

            String text = view.getText();

            long views = convertViewsToNumber(text);

            totalViews += views;

            System.out.println(text);

            if(totalViews >= 100000000) {
                break;
            }
                }
                  js.executeScript("window.scrollBy(0,2000)");

        Thread.sleep(3000);
        
                System.out.println("Search : " + searchItem);
                System.out.println("Total Views : " + totalViews);
        }
}       

       
        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */

        public static long convertViewsToNumber(String viewsText) {

    try {

        viewsText = viewsText.toUpperCase()
                             .replace("VIEWS", "")
                             .replace("WATCHING", "")
                             .replace(",", "")
                             .trim();

        if(viewsText.contains("K")) {

            return (long)(Double.parseDouble(
                    viewsText.replace("K", "")) * 1000);
        }

        else if(viewsText.contains("M")) {

            return (long)(Double.parseDouble(
                    viewsText.replace("M", "")) * 1000000);
        }

        else {

            return Long.parseLong(viewsText);
        }

    }

    catch(Exception e) {

        return 0;
    }
}
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);
                wrapp = new Wrappers(driver);
                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}