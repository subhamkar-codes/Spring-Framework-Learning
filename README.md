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

## 🛠️ Technologies

- Java
- Maven
- Spring Framework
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
