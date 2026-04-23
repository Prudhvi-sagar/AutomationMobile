# Mobile Automation — Customer & Seller Parallel Execution

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                    TestNG Parallel Suite                     │
│                   (testng-parallel.xml)                      │
│                                                             │
│   Thread 1 (Customer)          Thread 2 (Seller)            │
│   ─────────────────────        ──────────────────────       │
│   CustomerTest                 SellerTest                   │
│        │                            │                       │
│   Appium Server :4723          Appium Server :4724          │
│        │                            │                       │
│   Emulator-5554                Emulator-5556                │
└─────────────────────────────────────────────────────────────┘
```

## Prerequisites

### 1. Install Required Tools

| Tool             | Version  | Download |
|------------------|----------|----------|
| JDK              | 11+      | https://adoptium.net |
| Maven            | 3.8+     | https://maven.apache.org |
| Android Studio   | Latest   | https://developer.android.com/studio |
| Node.js          | 18+      | https://nodejs.org |
| Appium Server    | 2.x      | `npm install -g appium` |
| Appium Driver    | UiAutomator2 | `appium driver install uiautomator2` |

### 2. Environment Variables

```bash
# Add to system PATH / environment variables
JAVA_HOME    = C:\Program Files\Java\jdk-11
ANDROID_HOME = C:\Users\<YourUser>\AppData\Local\Android\Sdk
PATH         += %ANDROID_HOME%\platform-tools
PATH         += %ANDROID_HOME%\emulator
```

### 3. Create Two Android Emulators in Android Studio

Open **Android Studio → Device Manager → Create Device**:

| Emulator Name       | AVD Name          | Port        |
|---------------------|-------------------|-------------|
| Pixel_4_Customer    | Pixel_4_Customer  | 5554        |
| Pixel_4_Seller      | Pixel_4_Seller    | 5556        |

Use Android 12 (API 31) for both.

### 4. Place Your APK

```
src/test/resources/apps/marketplace.apk
```

Update `src/test/resources/config.properties` with the correct:
- `app.package` — run `aapt dump badging your.apk | grep package`
- `app.activity` — run `aapt dump badging your.apk | grep launchable-activity`

---

## How to Run

### Step 1 — Start both emulators

```bash
# Terminal 1
emulator -avd Pixel_4_Customer -port 5554

# Terminal 2
emulator -avd Pixel_4_Seller -port 5556
```

### Step 2 — Verify devices are connected

```bash
adb devices
# Should list:
#   emulator-5554   device
#   emulator-5556   device
```

### Step 3 — Start two Appium servers

```bash
# Terminal 3 — for Customer
appium --port 4723

# Terminal 4 — for Seller
appium --port 4724
```

### Step 4 — Run tests in parallel

```bash
mvn clean test
```

Or run directly via TestNG XML in IntelliJ/Eclipse (right-click `testng-parallel.xml` → Run).

---

## Project Structure

```
AutomationMobile/
├── pom.xml                                  ← Maven dependencies
├── testng-parallel.xml                      ← Parallel execution config
├── src/
│   ├── main/java/com/automation/
│   │   ├── base/
│   │   │   ├── DriverManager.java           ← ThreadLocal driver (key for parallel)
│   │   │   ├── BaseTest.java                ← Setup/teardown + role injection
│   │   │   └── BasePage.java                ← Shared Appium actions
│   │   ├── config/
│   │   │   └── ConfigReader.java            ← Reads config.properties
│   │   ├── pages/
│   │   │   ├── common/
│   │   │   │   └── LoginPage.java           ← Shared login screen
│   │   │   ├── customer/
│   │   │   │   ├── CustomerHomePage.java
│   │   │   │   └── ProductDetailPage.java
│   │   │   └── seller/
│   │   │       ├── SellerDashboardPage.java
│   │   │       └── AddProductPage.java
│   │   └── utils/
│   │       └── ScreenshotUtil.java          ← Auto screenshot on failure
│   └── test/
│       ├── java/com/automation/tests/
│       │   ├── customer/
│       │   │   └── CustomerTest.java        ← 5 customer test cases
│       │   └── seller/
│       │       └── SellerTest.java          ← 6 seller test cases
│       └── resources/
│           ├── config.properties            ← All device/credentials config
│           └── apps/
│               └── marketplace.apk          ← Place your APK here
└── test-output/
    ├── ExtentReport.html                    ← HTML test report
    └── screenshots/                         ← Failure screenshots
```

---

## Key Design Decisions

### ThreadLocal Driver (Why it matters for parallel)
`DriverManager` uses `ThreadLocal<AndroidDriver>` — each thread (customer/seller) gets its own driver instance that never conflicts with the other thread.

### Single APK, Two Roles
Both customer and seller use the **same APK** but connect to different emulators with different credentials. No need for two separate APKs unless the app has separate builds per role.

### Role Injection via TestNG XML
The `role` parameter in `testng-parallel.xml` is passed to `@BeforeClass` in `BaseTest`. This drives which config prefix (`customer.*` or `seller.*`) and which Appium server port is used.

---

## Updating Locators

All element locators are in the Page classes under `src/main/java/com/automation/pages/`.
Use **UIAutomator Viewer** (or **Appium Inspector**) to find correct resource-ids:

```bash
# Launch Appium Inspector
appium-inspector
# OR use Android Studio's Layout Inspector
```

Replace the placeholder `com.example.marketplace:id/...` IDs with real ones from your APK.
