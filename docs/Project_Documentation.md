# PageTurner Books – Test Automation Documentation

## 1. Project overview
Selenium WebDriver + TestNG + Maven automation project using the Page Object Model (POM)
for an online bookstore & library website.

## 2. Pages of the website
| Page        | Purpose                                   |
|-------------|-------------------------------------------|
| Home        | Welcome heading, Member Login popup       |
| About       | About the bookstore                       |
| Calculator  | Reading Budget Calculator (radio + inputs)|
| Pricing     | Membership plans                          |
| Contact     | Free 7-Day Reader Pass form               |

## 3. Selenium topics covered
| Test class            | Topics                                              |
|-----------------------|-----------------------------------------------------|
| NavigationTest        | navigate().to / back / forward / refresh            |
| TextAndButtonTest     | sendKeys, getText, getAttribute, isEnabled, click   |
| ClickAndKeysTest      | click, CTRL+A, BACK_SPACE, ENTER, TAB, ESCAPE       |
| CheckboxAndRadioTest  | radio buttons, checkboxes, isSelected, isEnabled    |
| ManageAndWindowTest   | timeouts, cookies, window size/position, new tab    |

## 4. How to run
1. Import as *Existing Maven Project*.
2. Right-click `testng.xml` > Run As > TestNG Suite  (or run `mvn clean test`).
3. Expected: Tests run: 8, Failures: 0, Errors: 0, BUILD SUCCESS.
