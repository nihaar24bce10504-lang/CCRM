# Campus Course & Records Manager (CCRM)

A comprehensive Java console application for managing university courses, students, enrollments, and grades.

## Features

- Student Management (CRUD operations)
- Course Management with search and filtering
- Enrollment system with credit limit validation
- Grading system with GPA calculation
- File import/export using NIO.2
- Backup and recovery system
- Reports and analytics using Stream API

## Java Evolution Timeline

- 1996: Java 1.0 released
- 2004: Java 5 (Generics, Autoboxing, Annotations)
- 2014: Java 8 (Lambdas, Stream API)
- 2017: Java 9 (Modules)
- 2021: Java 17 (LTS)

## Java Platform Comparison

| Aspect | Java SE | Java ME | Java EE |
|--------|---------|---------|---------|
| Target | Desktop/Server | Embedded/Mobile | Enterprise |
| Scope | Standard libraries | Limited libraries | Extended enterprise features |
| Use Case | General applications | IoT, mobile devices | Large-scale systems |

## Java Architecture

- **JDK**: Development tools + JRE
- **JRE**: Runtime environment + JVM  
- **JVM**: Executes Java bytecode

## How to Run

1. Ensure Java 11+ is installed
2. Clone the repository
3. Compile: `javac -d bin src/edu/ccrm/**/*.java`
4. Run: `java -ea -cp bin edu.ccrm.Main`

## Enabling Assertions

Use `-ea` flag: `java -ea -cp bin edu.ccrm.Main`