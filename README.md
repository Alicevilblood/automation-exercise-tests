# Automation Exercise Tests

Учебный проект UI-автотестов для сайта [automationexercise.com](https://automationexercise.com) —
демо-магазина, созданного для практики автоматизации тестирования.

## Стек
- Java 21
- Maven
- JUnit 5
- Selenium WebDriver 4
- Allure

## Структура проекта
- `src/main/java` — Page Object классы страниц (`LoginPage`, `HomePage`, `ProductsPage`, `CartPage`)
- `src/test/java` — тесты и базовый класс `BaseTest` (открытие и закрытие браузера)

## Реализованные проверки
| Тест | Что проверяет |
|---|---|
| `homePageTitleTest` | заголовок главной страницы |
| `loginHeaderIsVisibleTest` | на странице логина виден заголовок «Login to your account» |
| `loginWithIncorrectCredentialsTest` | при неверных email и пароле показывается ошибка |
| `loginWithCorrectCredentialsTest` | вход с верными данными, видна надпись «Logged in as» |
| `addProductToCartTest` | добавление товара в корзину и проверка, что он там виден |
| `addTwoProductsToCartTest` | добавление двух товаров в корзину |

## Как запустить
1. Установить JDK 21 и браузер Chrome.
2. Открыть проект в IntelliJ IDEA.
3. Запустить тесты одним из способов:
   - правый клик на `src/test/java` → **Run 'All Tests'**;
   - или в терминале: `mvn test`.
4. Открыть Allure-отчёт: `mvn allure:serve`.

## В планах
- [x] Регистрация пользователя и позитивный тест логина
- [x] Тесты корзины
- [x] Отчёты Allure
- [ ] API-тесты (REST Assured)
