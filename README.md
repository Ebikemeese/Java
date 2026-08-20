# Java Tutorial Codebase (W3Schools Comprehensive Guide)

This repository contains runnable Java programs covering all concepts from the [W3Schools Java Tutorial](https://www.w3schools.com/java/).

---

## 📚 Curriculum & Module Structure

### 1. Java Basics (`01-basics/` & Existing Starter Folders)
- **`1-hello/Main.java`**: Java syntax, `System.out.println()`, `System.out.print()`, printing numbers & math.
- **`2-comments/Main.java` & `01-basics/Comments.java`**: Single-line (`//`), multi-line (`/* */`), and Javadoc comments.
- **`3-data-types/Primitive.java`**: All 8 primitive data types (`byte`, `short`, `int`, `long`, `float`, `double`, `boolean`, `char`) and ASCII values.
- **`3-data-types/NonPrimitive.java`**: Reference types (Strings, Arrays, Objects).
- **`variables/Main.java` & `variables/Var.java`**: Variable declaration, multiple assignment, `final` constants, identifiers, and Java 10+ local variable type inference (`var`).
- **`concatenation/Main.java`**: String concatenation with `+` vs `.concat()`, String vs Number addition rules.
- **`01-basics/TypeCasting.java`**: Widening (automatic) vs Narrowing (manual) casting with practical percentage calculation.
- **`01-basics/Operators.java`**: Arithmetic, Assignment, Comparison, Logical, and Bitwise operators.
- **`01-basics/Strings.java`**: String methods (`length`, `toUpperCase`, `toLowerCase`, `indexOf`, `charAt`, `substring`, `replace`, `equals`), and escape characters (`\n`, `\t`, `\"`, etc.).
- **`01-basics/MathMethods.java`**: `Math.max()`, `Math.min()`, `Math.sqrt()`, `Math.abs()`, `Math.random()`, `Math.pow()`, `Math.round()`, `Math.ceil()`, `Math.floor()`.
- **`01-basics/Booleans.java`**: Boolean values, relational expressions, real-life voting age and gatekeeper checks.

---

### 2. Control Flow (`02-control-flow/`)
- **`01_IfElse.java`**: `if`, `else`, `else if`, short-hand ternary operator (`? :`), positive/negative/zero checks, even/odd logic.
- **`02_SwitchStatements.java`**: `switch`, `case`, `break`, `default`, multi-case grouping, and String switching.
- **`03_WhileLoops.java`**: `while` loops, `do...while` loops, countdown and dice roll simulation.
- **`04_ForLoops.java`**: Standard `for` loops, loop counting, nested loops, multiplication tables, and enhanced `for-each` loops.
- **`05_BreakContinue.java`**: `break` and `continue` in `for` and `while` loops.

---

### 3. Arrays (`03-arrays/`)
- **`01_SingleDimensionalArrays.java`**: Array declaration, element indexing, modifying elements, array length, `for` and `for-each` traversal, calculating average & finding lowest element.
- **`02_MultidimensionalArrays.java`**: 2D arrays (matrices), accessing elements, nested loop traversal, and jagged arrays.

---

### 4. Methods (`04-methods/`)
- **`01_MethodsAndParameters.java`**: Method declaration, calling methods, single/multiple parameters, return values, and conditional logic inside methods.
- **`02_MethodOverloading.java`**: Overloading methods by parameter types (int vs double vs String) and parameter count.
- **`03_Scope.java`**: Method scope, block scope (`{ }`), and loop variable scope.
- **`04_Recursion.java`**: Recursive methods, base cases / halting conditions, sum of range, factorial ($n!$), and Fibonacci sequence.

---

### 5. Object-Oriented Programming (OOP) Basics (`05-oop-basics/`)
- **`01_ClassesAndObjects.java`**: OOP concept, classes as blueprints, creating multiple object instances.
- **`02_ClassAttributes.java`**: Accessing & modifying fields, object state isolation, and `final` attributes.
- **`03_ClassMethods.java`**: Static methods (called without objects) vs Public/Instance methods (called via objects).
- **`04_Constructors.java`**: Default constructor, parameterized constructors, constructor overloading, and the `this` keyword.
- **`05_Modifiers.java`**: Access modifiers (`public`, `private`, `protected`, default) and non-access modifiers (`static`, `final`, `abstract`).
- **`06_Encapsulation.java`**: Data hiding, `private` attributes, getters and setters, business logic validation.
- **`07_PackagesAndApi.java`**: Java built-in API packages (`java.util.*`, `java.io.*`, `java.time.*`), `import` statements, and user-defined packages.

---

### 6. OOP Advanced Concepts (`06-oop-advanced/`)
- **`01_Inheritance.java`**: Superclasses, subclasses, `extends` keyword, and `protected` member inheritance.
- **`02_Polymorphism.java`**: Method overriding, polymorphism hierarchies, and polymorphic arrays.
- **`03_InnerClasses.java`**: Non-static inner classes, accessing outer class private members, and static nested classes.
- **`04_Abstraction.java`**: Abstract classes, `abstract` methods, concrete subclasses (`Shape`, `Circle`, `Rectangle`).
- **`05_Interfaces.java`**: `interface` keyword, implementing multiple interfaces, interface constants, and default methods.
- **`06_Enums.java`**: `enum` keyword, enum in `switch` statements, `values()` iteration, and enums with custom fields & constructors.

---

### 7. User Input, Date/Time & Wrapper Classes (`07-user-input-and-dates/`)
- **`01_ScannerUserInput.java`**: `java.util.Scanner` with `nextLine()`, `nextInt()`, `nextDouble()`, `nextBoolean()`.
- **`02_DateAndTime.java`**: `LocalDate`, `LocalTime`, `LocalDateTime`, and `DateTimeFormatter` pattern formatting.
- **`03_WrapperClasses.java`**: `Integer`, `Double`, `Character`, `Boolean`, Autoboxing, Unboxing, `toString()`, and `Integer.parseInt()`.

---

### 8. Collections Framework (`08-collections/`)
- **`01_ArrayListDemo.java`**: Dynamic arrays, `add()`, `get()`, `set()`, `remove()`, `size()`, `clear()`, and `Collections.sort()`.
- **`02_LinkedListDemo.java`**: `LinkedList` operations (`addFirst()`, `addLast()`, `removeFirst()`, `removeLast()`, `getFirst()`, `getLast()`), performance comparison with `ArrayList`.
- **`03_HashMapDemo.java`**: Key-value pairs, `put()`, `get()`, `remove()`, `keySet()`, `values()`, entry iteration.
- **`04_HashSetDemo.java`**: Unique element collections, `add()`, `contains()`, `remove()`, membership checks.
- **`05_IteratorDemo.java`**: `Iterator` pattern, `hasNext()`, `next()`, and safe item removal during collection iteration.

---

### 9. Exceptions Handling (`09-exceptions/`)
- **`01_TryCatchFinally.java`**: `try`, `catch`, `finally` blocks, and multi-catch error handling.
- **`02_ThrowAndThrows.java`**: The `throw` keyword for explicit exception throwing and `throws` for checked exceptions.
- **`03_CustomExceptions.java`**: User-defined checked exceptions (`extends Exception`) and unchecked exceptions (`extends RuntimeException`).

---

### 10. Advanced Java Features (`10-advanced-features/`)
- **`01_RegularExpressions.java`**: `java.util.regex.Pattern`, `Matcher`, flags, regex extraction, and email format validation.
- **`02_ThreadsAndConcurrency.java`**: Multithreading with `extends Thread` and `implements Runnable`, `start()`, `join()`, `isAlive()`, and `synchronized` methods for thread safety.
- **`03_LambdaExpressions.java`**: Lambda syntax `(params) -> expression`, `Consumer<T>`, and custom `@FunctionalInterface`.

---

### 11. File Handling (`11-file-handling/`)
- **`01_FileInfoAndCreation.java`**: `java.io.File`, `createNewFile()`, `exists()`, `getName()`, `getAbsolutePath()`, `canRead()`, `canWrite()`, `length()`.
- **`02_WriteToFile.java`**: `java.io.FileWriter` and write streams.
- **`03_ReadFromFile.java`**: Reading text files line-by-line with `Scanner`.
- **`04_DeleteFile.java`**: Deleting files and directories using `file.delete()`.

---

## 🚀 How to Compile and Run

To compile and run any Java file, open PowerShell or Terminal in the respective directory:

```powershell
# Compile the file
javac FileName.java

# Run the compiled bytecode
java FileName
```

### Quick Run (Java 11+)
You can also run `.java` files directly without an explicit compile step:
```powershell
java 01-basics/HelloWorldAndOutput.java
```
