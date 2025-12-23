# Autotests Project (Java)

## Описание
Проект содержит автоматизированные тесты на Java для веб и мобильного приложения Wikipedia.
Конфигурация тестов вынесена в отдельный класс и настраивается через `config.properties`
или системные параметры JVM.

## Стек технологий
- Java
- Selenium WebDriver (веб-тесты)
- Appium (мобильные тесты)
- JUnit
- Maven / Gradle (в зависимости от сборки)

## Структура конфигурации
Класс `TestConfiguration` отвечает за загрузку и предоставление настроек:

### Web
- `web.base.url` — базовый URL (по умолчанию https://en.wikipedia.org)
- `browser` — браузер (chrome по умолчанию)
- `headless` — запуск браузера в headless-режиме
- `web.driver.timeout` — таймаут ожидания WebDriver
- `page.load.timeout` — таймаут загрузки страницы

### Mobile (Appium)
- `appium.server.url` — URL Appium-сервера
- `device.name` — имя устройства
- `platform.version` — версия Android
- `app.package` — пакет приложения
- `app.activity` — стартовая activity
- `appium.timeout` — таймаут Appium
- `appium.noreset` — сброс состояния приложения

### Test
- `screenshot.on.failure` — снятие скриншота при падении теста
- `test.environment` — окружение запуска (local и т.д.)

## Запуск тестов
Настройки можно переопределять через JVM-параметры:
```
-Dbrowser=chrome -Dheadless=true
```

Тесты запускаются стандартными средствами сборщика проекта.
