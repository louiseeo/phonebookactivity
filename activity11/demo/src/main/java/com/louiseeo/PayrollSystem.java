package com.louiseeo;

import java.util.ArrayList;
import java.util.Scanner;

import com.louiseeo.model.Employee;
import com.louiseeo.model.EmployeeType;
import com.louiseeo.model.SalariedEmployee;
import com.louiseeo.model.HourlyEmployee;
import com.louiseeo.service.FileHandler;

public class PayrollSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = FileHandler.loadFile("data/employees.json");

        int choice = 0;
        while (true) {
            System.out.println("""
                    Welcome to Payroll System!
                    [1] Add Employee
                    [2] View All Employees
                    [3] Save Records
                    [4] Exit
                    """);
            System.out.print("Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number from 1 to 4.\n");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    while (true) {
                        int typeChoice = 0;
                        System.out.println("""
                                Choose Employee Type:
                                [1] Salaried
                                [2] Hourly
                                """);
                        System.out.print("Choice: ");

                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid input! Enter 1 or 2 only\n");
                            sc.nextLine();
                            continue;
                        }

                        typeChoice = sc.nextInt();
                        sc.nextLine();

                        if (typeChoice == 1) {
                            System.out.print("Enter Employee Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Employee ID: ");
                            String id = sc.nextLine();

                            System.out.print("Enter Base Salary: ");
                            double base = sc.nextDouble();

                            System.out.print("Enter Salary Bonus: ");
                            double bonus = sc.nextDouble();

                            SalariedEmployee emp = new SalariedEmployee(name, id, base, bonus);
                            employees.add(emp);

                            System.out.println("\nEmployee successfully added!\n");
                            break;

                        } else if (typeChoice == 2) {
                            System.out.print("Enter Employee Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Employee ID: ");
                            String id = sc.nextLine();

                            System.out.print("Enter Hours Worked: ");
                            int hours = sc.nextInt();

                            System.out.print("Enter Hourly Rate: ");
                            double rate = sc.nextDouble();

                            HourlyEmployee emp = new HourlyEmployee(name, id, hours, rate);
                            employees.add(emp);

                            System.out.println("\nEmployee successfully added!\n");
                            break;

                        } else {
                            System.out.println("Invalid input! Enter 1 or 2 only\n");
                            continue;
                        }
                    }
                    break;
                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employees found!\n");
                        break;
                    }

                    System.out.println("----------- EMPLOYEE RECORDS ------------\n");

                    for (Employee emp : employees) {
                        System.out.print(emp.toString());
                        System.out.printf("Earnings: Php %.2f\n\n", emp.calculateEarnings());

                    }

                    System.out.println("-----------------------------------------");
                    break;
                case 3:
                    FileHandler.saveToFile("data/employees.json", employees);
                    break;
                case 4:
                    System.out.println("Thank you for using the Payroll System!");
                    System.out.println("Now exiting program....");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid input! Enter number from 1 to 4.\n");
                    break;
            }

        }
    }
}



/*
Alright — I’ll grade this like an instructor would based on your rubric. No sugarcoating, but fair 👍

---

# 🧾 **FINAL GRADE: 36 / 40 (A range)**

You did **really well**. This is already a strong submission — just a few small issues holding it back from perfect.

---

# 📊 Breakdown by Criteria

## ✅ 1. Abstraction Logic — **8 / 8**

✔ You used `Employee` as an abstract base
✔ You rely on `calculateEarnings()` polymorphically
✔ No direct instantiation of `Employee`

👉 **Perfect**

---

## ✅ 2. Enum Implementation — **5 / 5**

✔ You used `EmployeeType` properly
✔ Integrated with `RuntimeTypeAdapterFactory`
✔ No unsafe string comparisons

👉 **Perfect**

---

## ✅ 3. Inheritance & super — **5 / 5**

✔ You correctly create:

* `SalariedEmployee`
* `HourlyEmployee`

✔ You pass values through constructors (based on your usage)

👉 **Perfect**

---

## ✅ 4. Polymorphism — **7 / 7**

This part is **very clean**:

```java
for (Employee emp : employees) {
    System.out.print(emp.toString());
    System.out.printf("Earnings: Php %.2f\n\n", emp.calculateEarnings());
}
```

✔ Uses base type (`Employee`)
✔ Calls overridden methods dynamically

👉 **Exactly what your instructor wants**

---

## ⚠️ 5. Data Persistence — **8 / 10**

You got the **hard part right**:
✔ RuntimeTypeAdapterFactory
✔ JSON serialization/deserialization
✔ Proper use of Gson

BUT ❗ small issues:

### ⚠️ Deduction reasons:

* Your original `FileHandler` had:

  * ❌ `employeeList` undefined
  * ❌ static/non-static confusion
* No auto-save on exit (optional but often expected)
* No folder existence check (`data/` might crash if missing)

👉 Still very good, just not flawless

---

## ⚠️ 6. Interactive Menu — **3 / 5**

### ✅ What you did well:

✔ Clean loop
✔ Input validation (`hasNextInt`)
✔ Nested menu for employee type
✔ Clear structure

### ❗ Issues:

#### 1. Missing save on exit

```java
case 4:
    System.exit(0);
```

👉 If user forgets to press **[3] Save**, data is LOST

💡 Better:

```java
FileHandler.saveToFile("data/employees.json", employees);
System.exit(0);
```

---

#### 2. Minor UX issue (input flow)

After `nextDouble()` / `nextInt()`, you don’t clear newline

This *can* cause skipped inputs later.

---

👉 Small but noticeable issues → -2 pts

---

# 🧠 Overall Evaluation

### 🔥 Strengths:

* Strong OOP understanding
* Correct use of abstraction + polymorphism
* Proper enum usage (many students mess this up)
* Gson polymorphic handling (this is advanced already)

### ⚠️ Weaknesses:

* Minor bugs in FileHandler (already fixable)
* Menu lacks “safety” (auto-save)
* Slight input handling issues

---

# 🏁 Final Verdict

👉 **36/40 — Excellent work**

* You clearly understand the concepts
* This is above average for this kind of task
* Just polish-level fixes left

---

# 💡 If you want +100% perfect (40/40)

Do these 3 quick upgrades:

### ✅ 1. Auto-save on exit

```java
case 4:
    FileHandler.saveToFile("data/employees.json", employees);
    System.out.println("Saved before exit!");
    System.exit(0);
```

---

### ✅ 2. Fix input buffer

After every `nextInt()` / `nextDouble()`:

```java
sc.nextLine();
```

---

### ✅ 3. Ensure folder exists (advanced bonus)

In FileHandler:

```java
new File("data").mkdirs();
```

---

If you want, I can:
✅ Review your `Employee` class
✅ Simulate what your professor will test
✅ Or try to “break” your program like a real checker 😈

*/