# Design Patterns in Java

A collection of object-oriented design pattern implementations in Java using Gradle.

---

## Implemented Patterns

### 1. Decorator Pattern (`org.decoratorpattern`)
* **Category:** Structural Design Pattern
* **Intent:** Dynamically attach additional responsibilities or behaviors to an object at runtime without modifying its source code or creating a subclass explosion ($2^n$).
* **Real-World Use Case:** Multi-channel Notification System (`EmailNotify` wrapped dynamically with `SMSDecorator` and `SlackDecorator` based on user preferences).
* **Core Components:**
  * `INotifier` — Component interface defining `send(String message)`
  * `EmailNotify` — Concrete component providing the base email notification
  * `NotifierDecorator` — Abstract base decorator holding a reference to the wrapped `INotifier`
  * `SMSDecorator` & `SlackDecorator` — Concrete decorators adding SMS and Slack alerts at runtime

### 2. Singleton Pattern (`org.singletonpattern`)
* **Category:** Creational Design Pattern
* **Intent:** Ensure a class has only one instance across the entire application/JVM and provide a single global access point to it.
* **Real-World Use Case:** Shared `DatabaseConnection` pool manager and `AppConfig` environment settings loaded once into memory.
* **Core Components:**
  * `DatabaseConnection` — Thread-safe lazy initialization using the **Bill Pugh static inner helper** approach
  * `AppConfig` — Thread-safe **Enum Singleton** protected against reflection and serialization attacks
  * `Main` — Client verifying single-instance identity (`db1 == db2`)

---

## Project Structure

```text
DesignPatterns/
├── src/main/java/org/
│   ├── decoratorpattern/
│   │   ├── INotifier.java
│   │   ├── EmailNotify.java
│   │   ├── NotifierDecorator.java
│   │   ├── SMSDecorator.java
│   │   ├── SlackDecorator.java
│   │   └── NotificationService.java
│   └── singletonpattern/
│       ├── DatabaseConnection.java
│       ├── AppConfig.java
│       └── Main.java
├── build.gradle
└── settings.gradle
