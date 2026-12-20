# Technical Assessment

**Title:** String Transformation Library & Health Index ML Pipeline  
**Time:** 3 Hours | **Marks:** 10 | **Languages:** Mixed allowed  
* **Part A:** Any OOP language, built as an **importable library**.  
* **Part B:** Python (or similar), as a **normal script/notebook** (no library needed).

---

## Rules
1. Fork and clone the starter repo first.
2. Read input from the given **`lipsum.txt`** file. Do not hardcode the text.
3. Follow the exact file grouping below (so partial marks can be given).
4. Do **not** use built-in math libraries (like `numpy.linalg.det`) for the determinant.
5. No decryption / reverse step is needed.

---

## Part A: OOP Library

1. **`matrix_ops.*`** *(Matrix generator + Determinant)*
   * Generate a random $4 \times 4$ integer matrix.
   * Calculate its exact integer determinant $k$ from scratch.
   * Do **not** regenerate the matrix—handle **negative values** and **values greater than 26** directly using modulo arithmetic (and allow $k = 0$ or $k \bmod 26 = 0$ cleanly as a zero shift).
2. **`key_store.*`**
   * Save $k$ into a local file named **`.key`**.
3. **`text_reader.*`**
   * Safely read **`lipsum.txt`** (handle missing file, empty file, encoding errors, and newlines).
4. **`validator_serializer.*`** *(Validator + Rotator + Serializer)*
   * Allow only `A–Z`, `a–z`, space (` `), `.`, `,`, and `_`. If any number or other symbol is found, raise a custom exception (`InvalidCharacterError`).
   * Shift letters (`A–Z`, `a–z`) by $k$ using modulo math (handle negative and values greater than 26). Keep ` `, `.`, `,`, `_` unchanged.
   * Convert characters to two-digit numbers separated by a single space:
     * `A–Z` / `a–z` → `01` to `26` (`A` = `01`, `B` = `02`, ..., `Z` = `26`)
     * Space (` `) → `00`
     * Full stop (`.`) → `27`
     * Comma (`,`) → `28`
     * Underscore (`_`) → `30`
     * *(Example: with $k \bmod 26 = 1$, `"A"` → `02`, `"B"` → `03`, `"Z"` → `01`, so `"Az, b_."` → `"Ba, c_."` → `02 01 28 00 03 30 27`)*
   * Save the output text / numeric tokens in `encrypted.txt`.
5. **`main/init`**
   * Run all steps in order and combine all operations from other files to this single file as imports and make this set usabale as a library by other users.

---

## Part B: File Handling & ML

**`model.py`** *(CSV + health index prediction )*
   * Group those tokens into chunks of 3 and save them to **`gym_health_data.csv`**:
     * Col 1: `weekly_workout_hours` (00-30)
     * Col 2: `equipment_quality` (00–30)
     * Col 3: `health_index` (00–30)
   * Safely load the CSV, convert to numeric, clip out-of-range values (`00-30` for all), handle missing values (median fill), and check zero nulls remain.
   * Split 80/20 **before** scaling. Fit `StandardScaler` on train only. Train `LinearRegression` to predict `health_index` and print **MAE**, **RMSE**, and **$R^2$**.

---

## Part C: Git & GitHub

1. **Fork** and **clone** the starter repo.
3. Make **at least one separate commit for each new file**.
4. **Upload your output files** (`encrypted.txt`, `gym_health_data.csv`, saved plots/results).
5. Add **`.key`** (plus cache/venv files) to **`.gitignore`**. Do **not** push `.key`.
6. **Merge** into `main` keeping commit history, push .

---

## Marking Scheme (10 Marks)

| Criterion | Marks | Focus |
| :--- | :---: | :--- |
| **1. Git & GitHub** | **1.0** | Fork, clone, branches, 1 commit per file, merge, output files uploaded, `.key` in `.gitignore`. |
| **2. Clean Code & OOP Library** | **2.0** | Exact file grouping, clean code, Part A usable as an importable library. |
| **3. $4 \times 4$ Matrix Determinant** | **1.0** | Computed from scratch, exact integer math, handles zero, negative, and values greater than 26 without regenerating. |
| **4. Shift, Encoding & Validation** | **2.0** | Correct rotation, `01–26` / `00` / `27` / `28` / `30` codes, custom exception on bad chars. |
| **5. File Handling** | **2.0** | Reading `lipsum.txt`, saving `.key`, `encrypted.txt`, and `gym_health_data.csv`, safe loading/errors. |
| **6. ML Model** | **2.0** | Cleaning, leak-free split + `StandardScaler`, `LinearRegression`, MAE/RMSE/$R^2. |
| **Total** | **10.0** | |

*Partial marks will be given for every working, separate file even if another part fails.*