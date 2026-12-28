# Spring Framework Learning

A collection of hands-on projects and practical experiments documenting my journey of learning Java, Maven, and the Spring Framework.

## 📚 About This Repository

This repository contains independent projects created while following tutorials, exploring concepts, and practising Java development.

Each project has its own Maven structure and can be explored separately.

## 📁 Repository Structure

```
Spring-Framework-Learning/
├── MavenDemo/
├── CoreDemo/
├── SpringCoreDemo/
├── BeanInitializationDemo/
├── BeanScopeDemo/
├── CircularDependencyDemo/
├── BeanLifeCycleDemo/
├── XMLBasedConfigDemo/
├── SpringBootCoreDemo2/
├── SpprinBootApplicationProperty/
├── curdSpringBootDemo/
├── ServletCurdDemo/
├── SpringMVC/
├── curdDto/
├── demo/
├── .gitignore
└── README.md
```

## 📂 Projects

| Project | What it covers |
|---------|----------------|
| `MavenDemo` | Maven project structure and dependency management |
| `CoreDemo` | Spring Core practice |
| `SpringCoreDemo` | The Spring IoC container: `ApplicationContext`, component scanning, beans and dependency injection (see below) |
| `BeanInitializationDemo` | Eager and lazy bean initialization, and `@Lazy` (see below) |
| `BeanScopeDemo` | Bean scopes: singleton and prototype (see below) |
| `CircularDependencyDemo` | Two beans that depend on each other, and how to break the cycle (see below) |
| `BeanLifeCycleDemo` | The bean life cycle: initialization and destruction callbacks, and Aware interfaces (see below) |
| `XMLBasedConfigDemo` | XML-based configuration: defining beans in XML, constructor and setter injection, and importing config files (see below) |
| `SpringBootCoreDemo2` | Spring Boot basics: starter dependencies and what `@SpringBootApplication` combines (see below) |
| `SpprinBootApplicationProperty` | Spring Boot settings: `application.properties`, `@ConfigurationProperties` and `@Value`, and `ApplicationRunner` (see below) |
| `curdSpringBootDemo` | A CRUD REST API with Spring Data JPA and MySQL, with soft delete (see below) |
| `ServletCurdDemo` | CRUD with a plain servlet and in-memory storage, packaged as a WAR (see below) |
| `SpringMVC` | Spring MVC without Boot: embedded Tomcat, a manually registered `DispatcherServlet` and in-memory storage |
| [`curdDto`](curdDto/) | REST API with request and response DTOs and validation on create |
| `demo` | Practice project |

## 🌱 SpringCoreDemo: What I Learned

### IoC container and beans

- Instead of creating objects with `new`, Spring creates and manages them. These managed objects are called **beans**, and they live in the **Spring context**.
- Beans can be configured in two ways: annotation based, or XML configuration. This project uses the annotation-based way.
- Spring uses the **Java Reflection API** to find and create beans.
- An `AnnotationConfigApplicationContext` is created from a configuration class.

### Configuration

- A config class is marked with `@Configuration` and `@ComponentScan("package.name")`.
- `@ComponentScan` scans the given package and its sub-packages.
- `@Component` on a class makes Spring create a bean for it automatically.

### How the container starts up

1. Spring starts the `ApplicationContext`.
2. It reads the config class (`AppConfig.java`, which has `@ComponentScan`).
3. It processes `@ComponentScan`.
4. It finds the classes marked `@Component`.
5. It creates bean definitions.
6. It creates the objects.
7. The application then uses these beans.

### Dependency injection

`@Autowired` marks where Spring should inject a dependency. There are three kinds of injection:

| Type | Notes |
|------|-------|
| Constructor injection | The recommended way |
| Setter injection | Works with `@Autowired`, but less recommended |
| Field injection | Works with `@Autowired`, but not recommended |

### Several implementations of one interface

- Put `@Component` on each class that implements the interface.
- With more than one candidate, mark the default one with `@Primary`.
- By default a bean is named after its class in camelCase (for example `cardPayment`).
- To pick a specific bean, or to change its name, use `@Qualifier("name")`.
- `@Bean` is another way to define a bean, as an alternative to `@Component`.

## 🔄 CircularDependencyDemo: What I Learned

- A circular dependency is when two beans need each other: A depends on B and B depends on A, so neither can be fully built before the other.
- Constructor injection cannot resolve it, because each constructor needs the other bean to exist already.
- Field injection and setter injection can resolve it, because Spring creates the object first and injects the dependency afterwards.
- `@Lazy` on one of the injection points also breaks the cycle.

## 🎯 BeanScopeDemo: What I Learned

The scope decides how many instances of a bean Spring creates.

| Scope | Behaviour | Typically used for |
|-------|-----------|--------------------|
| `singleton` (default) | One shared instance per container. Every `getBean()` call and every injection gets the same object | Stateless beans |
| `prototype` | A new instance each time the bean is requested with `getBean()` | Stateful beans |

Other scopes, used in web applications: request, session and application.

## ⏱️ BeanInitializationDemo: What I Learned

- **Eager initialization:** the bean is created when the container starts.
- **Lazy initialization:** the bean is created only when it is first needed.
- Singleton beans are eager by default. Prototype beans are created only when they are requested.
- `@Lazy` delays creating a bean until it is first needed.

## ♻️ BeanLifeCycleDemo: What I Learned

Spring creates a bean, manages it, and destroys it.

### Bean definition

Before creating an object, Spring reads a bean definition. It holds the bean name, the bean class, the scope, whether the bean is lazy, and its dependencies.

### Life cycle of a singleton bean

A singleton bean is eager, so it goes through these steps when the container starts:

1. The IoC container starts.
2. Spring reads the configuration.
3. Spring reads the bean definitions.
4. The object is created (the constructor runs).
5. Dependencies are injected.
6. The Aware interfaces are called.
7. The initialization callbacks run.
8. The bean is ready.
9. The destruction callbacks run when the context is closed (`context.close()`).
10. The bean is destroyed.

### Callback methods

A callback method is a method that Spring calls itself, at a fixed point in the life cycle.

**Initialization callbacks**

| Way | How |
|-----|-----|
| `InitializingBean` | Implement the interface and its `afterPropertiesSet()` method |
| Init method | `@Bean(initMethod = "name")` |
| `@PostConstruct` | An annotation from the Jakarta annotation library |

**Destruction callbacks**

| Way | How |
|-----|-----|
| `DisposableBean` | Implement the interface and its `destroy()` method |
| Destroy method | `@Bean(destroyMethod = "name")` |
| `@PreDestroy` | An annotation from the Jakarta annotation library |

### Aware interfaces

A bean can implement an Aware interface so that Spring hands it something about the container:

- `BeanNameAware`: Spring calls `setBeanName(String name)` with the bean's name.
- `ApplicationContextAware`: Spring calls `setApplicationContext(...)` with the application context.

### What the demo does

- `CartService` builds its map in the constructor, fills it in a `@PostConstruct` method and clears it in a `@PreDestroy` method.
- `UserService` implements `BeanNameAware` and `ApplicationContextAware`.
- `OrderService` gets `PaymentService` through constructor injection.
- `Main` creates the context from `AppConfig`, uses the beans, and then closes the context.

## 📄 XMLBasedConfigDemo: What I Learned

Spring can read its configuration metadata in two ways: from annotations or from XML. Either way, the IoC container reads it and builds the beans.

### Starting the container from XML

The container is created with `ClassPathXmlApplicationContext("AppConfig.xml")`. It loads the XML file from the classpath, which here is the `resources` folder.

### Defining and getting a bean

A bean is defined with `<bean id="..." class="..."/>`. The `id` is the bean's name and `class` is its fully qualified class name.

A bean can be fetched in three ways:

| Way | Example |
|-----|---------|
| By type | `context.getBean(UserService.class)` |
| By id | `(OrderService) context.getBean("orderService")`, which needs a cast |
| By id and type | `context.getBean("orderService", OrderService.class)`, which needs no cast |

### Dependency injection in XML

| Kind | XML | Needs |
|------|-----|-------|
| Constructor injection | `<constructor-arg ref="upiPaymentService"/>` | A constructor with that parameter |
| Setter injection | `<property name="paymentService" ref="paymentService"/>` | A setter, and a no-argument constructor |

- `ref` points to another bean. `value` gives a plain value.
- `<constructor-arg>` can pick the parameter by position (`index="0"`) or by name (`name="usernames"`).
- A `List` is given with `<list>` and one `<value>` for each item.

### Splitting the configuration

`<import resource="beans.xml"/>` pulls another XML file into this one. `AppConfig.xml` imports `beans.xml` and `beans2.xml`, and `Main` loads only `AppConfig.xml`.

### What the demo does

- `PaymentService` is an interface with two implementations, `UPIPaymentService` and `CardPaymentService`. Both are defined as beans.
- `OrderService` gets its payment service through constructor injection with `ref="upiPaymentService"`. Changing the `ref` to `cardPaymentService` switches the payment method.
- `UserService` gets a list of usernames through a constructor argument defined in `beans2.xml`.

## 🚀 SpringBootCoreDemo2: What I Learned

Spring Boot is configured the annotation-based way.

### Starter dependencies

A Spring Boot project gets its dependencies through **Spring Boot starters**. A starter is a ready-made dependency that is added to `pom.xml`.

### `@SpringBootApplication`

`@SpringBootApplication` goes on the main application class (`SpringBootCoreDemo2Application`). It combines three annotations:

| Annotation | What it is |
|------------|------------|
| `@SpringBootConfiguration` | The same as `@Configuration` |
| `@ComponentScan` | Scans for components, starting from the scan base package |
| `@EnableAutoConfiguration` | Turns on Spring Boot's auto-configuration |

The scan base package is the package of the main application class, so a bean must live in that package or one of its sub-packages to be found.

### What the demo has

The main application class `SpringBootCoreDemo2Application`, with `OrderService` and `PaymentService` in the same package.

## ⚙️ SpprinBootApplicationProperty: What I Learned

Spring Boot reads settings from `application.properties` in the `resources` folder, and the code can read those values in two ways.

### `application.properties`

Settings are written as `key = value` lines. This demo has four keys under the prefix `payment-properties`: `type`, `retryCount`, `enabled` and `timeout`.

### `@ConfigurationProperties`

- `@ConfigurationProperties(prefix = "payment-properties")` on a class (here `PaymentProperties`) makes Spring Boot fill the class's fields from the keys that start with that prefix, through the setters.
- `PaymentProperties` is also a `@Component`, so it can be injected like any other bean.

### `@Value`

`@Value("${key}")` injects a single property into a field or a constructor parameter. The text after a colon, as in `${key:default}`, is the default used when the key is missing.

### `ApplicationRunner`

A class that implements `ApplicationRunner` has its `run` method called by Spring Boot once the application has started. `DemoRunner` uses it to print the settings.

### What the demo does

- `PaymentProperties` holds the four settings.
- `PaymentGetaway` gets `PaymentProperties` through constructor injection and exposes the values.
- `DemoRunner` calls `PaymentGetaway.print()` when the application starts.

## 🧱 curdSpringBootDemo: What I Learned

A REST API for students, split into controller, service, repository and entity, using Spring Data JPA and MySQL.

| Method | Endpoint | Action |
|--------|----------|--------|
| POST | `/api/student/create` | Create a student |
| GET | `/api/student/get?id=1` | Read one student |
| GET | `/api/student/getAll` | Read all students |
| PUT | `/api/student/update?id=1` | Update a student |
| DELETE | `/api/student/delete?id=1` | Permanently delete |
| PATCH | Path being fixed | Soft delete |

Soft delete sets `deleted = true`. The row stays in the database, and read and update skip it.

**More to come:** this project is still in progress.

## 🌐 ServletCurdDemo: What I Learned

CRUD on users without Spring, using a Jakarta servlet on an external Tomcat.

| Method | Endpoint | Action |
|--------|----------|--------|
| POST | `/users` | Create a user |
| GET | `/users?id=1` | Read one user |
| GET | `/users` | Read all users |
| PUT | `/users?id=1` | Update a user |
| DELETE | `/users?id=1` | Delete a user |

Data is kept in a `HashMap`, so it is lost on restart. The project is packaged as `curd-app.war`.

## 🛠️ Technologies

- Java
- Maven
- Spring Framework
- Spring Boot
- IntelliJ IDEA

## 🎯 Goals

- Understand the fundamentals of the Spring Framework.
- Explore Maven and dependency management.
- Practise Java application development.
- Build a strong foundation for Spring Boot and backend development.

## 📈 Progress

This repository is continuously updated as I learn new concepts and build more projects.

## 👨‍💻 Author

**Subham Kar**

- GitHub: [@subhamkar-codes](https://github.com/subhamkar-codes)

---

*Learning by building. Improving one project at a time.*