# 🌡️ Temperature Conversion in Java

A simple Java console application that converts temperature between **Celsius ↔ Fahrenheit** using user input. This program demonstrates basic Java concepts such as classes, methods, loops, user input handling, and conditional statements.

---

## 📌 Features

* Convert **Celsius to Fahrenheit**
* Convert **Fahrenheit to Celsius**
* Interactive console menu
* Looping mechanism to continue conversions
* Clean, beginner-friendly structure

---

## 📁 Project Structure

```
├── MainCode.java
├── CelsiusToFaranite.java
└── FaraniteToCelsius.java
```

---

## 🧮 Formula Used

### Celsius → Fahrenheit

```
F = (C × 9/5) + 32
```

### Fahrenheit → Celsius

```
C = (F - 32) × 5/9
```

---

## ▶️ How to Run

1. Install **Java JDK**
2. Compile the files:

   ```bash
   javac MainCode.java
   ```
3. Run the program:

   ```bash
   java MainCode
   ```

---

## 📜 Code Snippet (Main Program)

```java
import java.util.Scanner;

public class MainCode {
    public static void main(String[] args) throws InterruptedException {
        Scanner scr = new Scanner(System.in);
        System.out.println("Hi Welcome to the Temperature convertion");
        CelsiusToFaranite a = new CelsiusToFaranite();
        FaraniteToCelsius b = new FaraniteToCelsius();
        do {
            System.out.println("Press \n 1 --> CtoF \n 2 --> FtoC \n\n");
            System.out.print("Enter the option: ");
            int userInp = scr.nextInt();
            if (userInp == 1) {
                System.out.print("Enter the Number you need to convert from C to F: ");
                int c = scr.nextInt();
                System.out.println("The C to F value will be: " + a.cTof(c) + "F");
            } else if (userInp == 2) {
                System.out.print("Enter the Number you need to convert from F to C: ");
                int f = scr.nextInt();
                System.out.println("The F to C value will be: " + b.fToc(f) + " C");
            }
            Thread.sleep(1000);
            System.out.print("Do you want to continue (y or n): ");
            String inp = scr.next().toLowerCase();
            if (inp.equals("n")) {
                break;
            }
        } while (true);
        scr.close();
    }
}
```

---

## 🛠️ Requirements

* Java 8 or above
* A code editor (VS Code, IntelliJ, Eclipse, etc.)

---

## 🌱 Future Enhancements

* Add GUI interface using JavaFX or Swing
* Add Kelvin conversion
* Provide exception handling for invalid input

---

## 🤝 Contributing

Feel free to fork this repository, make changes, and create pull requests.

---

## 📄 License

This project is open-source and free to use.

---
