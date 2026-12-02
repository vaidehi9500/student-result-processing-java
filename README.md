Copy the Markdown content below into a file named **`README.md`** in your repository (either directly on GitHub via **Add file → Create new file** or from VS Code):

```markdown
# Student Result Processing System (GUI)

A desktop Java application built using **Java Swing** and **File I/O** to enter student marks, automatically compute totals, CGPA, grades, and class rankings, and export formatted report cards to a text file.

---

## Features

* **Interactive Graphical User Interface (GUI):** Built with `JFrame`, `JTextField`, `JButton`, and `JTable` for smooth data entry and real-time result display.
* **Automated Result Calculation:**
  * Computes total marks across three subjects (out of 300).
  * Calculates **CGPA** (capped at 10.0) and assigns letter grades (`O`, `A+`, `A`, `B`, `C`, `F`).
* **Dynamic Class Ranking:** Automatically sorts students by total score in descending order and assigns ranks among classmates, properly handling tied scores.
* **Input Validation & Exception Handling:** Validates against empty fields, non-numeric entries, and out-of-range marks (must be between `0` and `100`).
* **Persistent File Export:** Saves formatted report cards for all entered students into `Student_Report_Cards.txt` using `BufferedWriter`.

---

## Technologies Used

* **Language:** Java (JDK 8 or higher)
* **GUI Framework:** Java Swing (`javax.swing`) & AWT (`java.awt`)
* **Data Structures:** `ArrayList` & `Comparator` (`java.util`)
* **File Handling:** `BufferedWriter` & `FileWriter` (`java.io`)

---

## Project Structure

```text
student-result-processing-gui/
├── StudentResultSystem.java   # Main source code (GUI, logic, ranking, file export)
├── Student_Report_Cards.txt   # Generated output file containing saved report cards
└── README.md                  # Project documentation

```

---

## How to Run

1. **Clone the repository:**
```bash
git clone [https://github.com/YOUR_USERNAME/student-result-processing-gui.git](https://github.com/YOUR_USERNAME/student-result-processing-gui.git)
cd student-result-processing-gui

```


2. **Compile the Java program:**
```bash
javac StudentResultSystem.java

```


3. **Run the application:**
```bash
java StudentResultSystem

```



---

## Usage

1. Enter the student's **Roll Number**, **Name**, and marks for **Subject 1**, **Subject 2**, and **Subject 3** (0–100).
2. Click **Calculate & Add Student** to display the computed Total, CGPA, Grade, and updated Rank in the table.
3. Repeat for all students in the class.
4. Click **Save Report Cards to File** to generate `Student_Report_Cards.txt` in the project directory.

```

---

### How to Add `README.md` to Your GitHub Repository

1. **Directly on GitHub (Fastest):**
   * Open your repository page on GitHub and click **Add a README** (or **Add file** $\rightarrow$ **Create new file**).
   * Name the file **`README.md`**, paste the Markdown above, and click **Commit changes**.

2. **From VS Code Terminal:**
   * Create a file named `README.md` inside your `java str` folder, paste the content, save it, and run:
     ```cmd
     git add README.md
     git commit -m "Add README.md"
     git push
     ```

```
