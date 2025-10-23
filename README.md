# Simple Command-Line Calculator 🧮

This is a straightforward, console-based calculator application written in Java. It allows users to perform basic arithmetic operations by entering two numbers and an operator.

## Features

* **Basic Arithmetic:** Supports Addition (`+`), Subtraction (`-`), Multiplication (`*`), and Division (`/`).
* **User Input:** Takes two numbers (doubles) and one operator (char) from the command line.
* **Error Handling:**
    * Provides an error message if the user enters an invalid operator.
    * Provides an error message for "Cannot divide by zero!" if the user attempts to divide by 0.

## How to Run

You must have the Java Development Kit (JDK) installed on your system to compile and run this program.

1.  **Save the file:** Make sure the code is saved as `Calculator.java` inside a folder named `calculator`.
2.  **Compile:** Open your terminal or command prompt. Navigate to the directory *containing* the `calculator` folder (the project root) and compile the code:
    ```bash
    javac calculator/Calculator.java
    ```
3.  **Run:** From the same root directory, run the program using its fully qualified name:
    ```bash
    java calculator.Calculator
    ```
4.  **Follow the prompts:** The application will ask you to enter your numbers and operator.

### Example Usage
