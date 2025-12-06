[2025] Appium + JUnit5 + Cucumber on Windows PC from scratch
=======

Preconditions:
--------------
You have Windows PC and you have no idea how to start mobile automation testing with Appium.

I. Install required software:
--------------------------
1. Install JDK (example oracle jdk-25).

   If you are a newbie in this, please check the following link: https://www.youtube.com/watch?v=fuXTyRRge3s

   - Set JAVA_HOME environment variable with value of the path to JDK folder \
     This PC (right click -> properties) -> '**System > About**' window will be opened.\
     Click **Advanced System Settings** link -> 'System Properties' settings will be opened.\
     Choose '**Advanced**' tab -> Environment variables.
   - I environment variables, add Path for JAVA_HOME/bin folder.\
     check the result using command in cmd: `java -version`
2. Install Android Studio.\
   If you are a newbie in this, please check the following link: https://www.youtube.com/watch?v=8gc5z3aKc6k \
   - Set ANDROID_HOME environment variable with value of the path to Android SDK folder \
     (the SDK is installed automatically with Android Studio).
    

     Default path is usually: 
     C:\Users\<YOUR_ACCOUNT>\AppData\Local\Android\Sdk
3. Install Node.js.\
   If you are a newbie in this, please check the following link: https://www.youtube.com/watch?v=kC56yUZCKu4 \
   Check installed Node.js by following command in cmd: `node`

4. Install Appium:\
   cmd: `npm install -g appium`\
   check in cmd: `appium -v`\
   run appium: `appium`
5. Install Appium Inspector \
   Link to the GitHub project: https://github.com/appium/appium-inspector \
   Click '**Releases**' link -> Assets section -> Download exe for win x64 \
   Install it \
   If you are a newbie in this, please check the following link: https://www.youtube.com/watch?v=9hdyYLPg3a4
6. Install UIAutomator2 appium driver \
   cmd: `appium driver install uiautomator2`


II. Create Android Virtual Device in Android Studio
-----------------------------------------------
Android Studio -> right side menu -> Device Manager icon.\
Click "+" button and choose device (make sure that you set needed Android API, phone orientation in the settings)


III. Start entire setup before writing the first testing script
---------------------------------------------------
1. Start Appium server\
   cmd: `appium` \
   Server wil be started on 0.0.0.0:4723
2. Start Virtual Device\
   Way 1:
   -----
   Android Studio - > launch(run) the Virtual Device created on the Section II.\
   Way 2:
   ----- 
   Open `C:\Users\<YOUR_ACCOUNT>\AppData\Local\Android\Sdk\emulator` \
   run in cmd:
   - `emulator -list-avds` (to see a list of created virtual devices)
   - `emulator -avd <virtual device name>` (start concrete virtual device)
   - `emulator @<virtual device name>` (the same as previous one)
3. Download a sample of mobile application \
   keywords for searching: sample application apk softonic \
   base url: https://demo-simple.en.softonic.com/android \
   apk url: https://en.softonic.com/download/demo-simple/android/post-download/v/2024-06-27-9139-demo?dt=internalDownload \
   DragAndDrop the APK to emulator \
   The application under test will be installed in emulator.

 
    Any APK can be used for testing, my project example is based on this sample application.


Capabilities:
-------------
- deviceName (open phone emulator -> settings -> about emulated device -> Device Name = sdk_gphone64_x86_64)
- udid (deviceName from 'adb devices' command, for example - emulator-5554)


    Check emulators installed:
    cmd: `adb devices`

- platformName (ANDROID)
- platformVersion (emulator -> settings -> about emulated device -> Android version = 16)
- automationName (UIAutomator2)

- appPackage: 
  - Install 'APK Info' app in emulator (virtual device) to get this info. 
  - Open the app, search your application under test. 
  - In the list of applications you can see tha appPackage info:
    - org.simple.clinic.staging
- appActivity: 
  - Choose the application, check the info:
  - Click 'Activities' section
    - org.simple.clinic.setup.SetupActivity


First Appium Program
--------------------
1. start appium server (cmd: appium)
2. launch application under test in Android Studio / Android SDK.
3. write code:
```
public class Example {

   static AppiumDriver driver;

   static void main() throws MalformedURLException, URISyntaxException {
   openMobileApp();
   }

   public static void openMobileApp() throws MalformedURLException, URISyntaxException {
   DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("appium:autoGrantPermissions", true);
        caps.setCapability("appium:deviceName", "sdk_gphone64_x86_64");
        caps.setCapability("appium:udid", "emulator-5554");
        caps.setCapability("appium:platformName", "ANDROID");
        caps.setCapability("appium:platformVersion", "16");
        caps.setCapability("appium:automationName", "UiAutomator2");
        caps.setCapability("appium:appPackage", "org.simple.clinic.staging");
        caps.setCapability("appium:appActivity", "org.simple.clinic.setup.SetupActivity");

        URL url = new URI("http://127.0.0.1:4723").toURL();
        driver = new AppiumDriver(url, caps);
   }
}
```

4. Set Appium Inspector. \
   add capabilities and start session

Locator strategies and selectors
--------------------------------
Strategies:
- id
- xpath
- name
- class name
- accessibility id
- android uiautomator
- ios predicate string | ios class chain


```
   driver.findElement(AppiumBy.<strategy>, "<selector>");
   driver.findElement(AppiumBy.CLASS_NAME, "button");
```

Cucumber
--------
There are some changes in Cucumber for interaction with JUnit5.
1. Please check the pom.xml file in the project for required dependencies.
2. Please check annotations in the TestRunner class.