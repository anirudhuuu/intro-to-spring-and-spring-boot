# Intro to Spring Framework and Spring Boot

Spring Boot project demonstrating core Spring Framework concepts including Beans, Dependency Injection, and Auto-Configuration.

## Table of Contents

- [Overview](#overview)
- [Key Concepts](#key-concepts)
- [Learning Resource](#learning-resources)

## Overview

This project demonstrates fundamental Spring Framework concepts:

- Beans and Bean Configuration
- Dependency Injection (constructor-based)
- Auto-Configuration
- Conditional Beans
- Component Scanning
- Lifecycle Callbacks

## Key Concepts

### Beans and Bean Configuration

The `AppConfig` class demonstrates manual bean creation using `@Configuration` and `@Bean`:

```java
@Configuration
public class AppConfig {
    @Bean
    PaymentService paymentService() {
        return new PaymentService();
    }
}
```

### Dependency Injection

Constructor-based dependency injection is used in the main application class:

```java
@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
    final NotificationService notificationService;

    public Module1IntroductionApplication(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
}
```

### Component Scanning

Classes annotated with `@Component` are automatically discovered:
- `PaymentService`
- `EmailNotificationService`
- `SmsNotificationService`

### Conditional Beans

Notification services use `@ConditionalOnProperty` to conditionally create beans based on configuration:

```java
@ConditionalOnProperty(name = "notification.type", havingValue = "email")
public class EmailNotificationService implements NotificationService { ... }
```

### Qualifiers

Both notification implementations use `@Qualifier` to differentiate between multiple implementations:
- `@Qualifier("emailNotif")` for EmailNotificationService
- `@Qualifier("smsNotif")` for SmsNotificationService

### Lifecycle Callbacks

`PaymentService` demonstrates bean lifecycle management with `@PostConstruct` and `@PreDestroy`:

```java
@PostConstruct
public void afterInit() {
    System.out.println("Before payment bean is used...");
}

@PreDestroy
public void beforeDestroy() {
    System.out.println("Before destroying payment bean...");
}
```

## Learning Resources

PDF notes are available in the `notes/` directory:

- [Introduction to Spring Framework](./notes/01_Introduction_to_Spring_Framework.pdf)
- [Setting Up a Spring Boot Project](./notes/02_Setting_Up_a_Spring_Boot_Project.pdf)
- [Beans](./notes/03_Beans.pdf)
- [Dependency Injection](./notes/04_Dependency_Injection.pdf)
- [Auto-Configuration and Spring Boot Internal flow](./notes/05_Auto-Configuration_and_Spring_Boot_Internal_flow.pdf)
- [Maven](./notes/06_Maven.pdf)

### Extra Notes

- `PaymentService` is created both as a `@Component` and as a `@Bean` in `AppConfig` for demonstration
- The application uses `CommandLineRunner` to execute code after Spring context initialization
- Bean lifecycle callbacks are demonstrated in `PaymentService`
