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

---

## Project Structure

```text
DesignPatterns/
├── src/main/java/org/decoratorpattern/
│   ├── INotifier.java
│   ├── EmailNotify.java
│   ├── NotifierDecorator.java
│   ├── SMSDecorator.java
│   ├── SlackDecorator.java
│   └── NotificationService.java
├── build.gradle
└── settings.gradle
