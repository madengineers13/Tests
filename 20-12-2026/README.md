# Technical Assessment Repository

A repository for our 3-hour technical coding and ML assessment. Participants fork this repository, complete the task in their own folder using `lipsum.txt`, and submit their work via a Pull Request.

## Repository Structure

```
DD-MM-YYYY
├── lipsum.txt
├── question_paper.md
├── README.md
└── Your_Name/
    ├── .gitignore
    ├── matrix_ops.*
    ├── file_outputs.*
    ├── text_reader.*
    ├── validator_serializer.*
    ├── pipeline.*
    ├── main.py
    ├── encrypted.txt
    ├── gym_health_data.csv
```

* `lipsum.txt`: Provided input text file. Do not modify or hardcode its content.
* `question_paper.md`: Full problem statement, constraints, file grouping, and marking scheme.
* `Your_Name/`: Personal folder created by each participant to store their solution files, `.gitignore` (excluding `.key`), and generated output files.

## How to Attempt

1. **Fork & Clone the Repository**
   Fork this repository to your GitHub account, then clone it locally:

   ```bash
   git clone https://github.com/<your-username>/<repo-name>.git
   cd <repo-name>
   ```

2. **Read the Question Paper**
   Open `question_paper.md` to review the full problem statement, constraints, file grouping, and marking scheme. Your input text is provided in `lipsum.txt`.

3. **Create Your Submission Folder**
   Create a folder using your name or GitHub username:

   ```bash
   mkdir -p Your_Name
   ```

4. **Build Your Solution (on `main`)**
   Work directly on the `main` branch—**do not create separate feature branches**. Place each required module/function in its own separate file inside `Your_Name/` as specified in `question_paper.md`.

   * **Part A:** Build as an importable OOP library in any OOP language.
   * **Part B:** Build as a normal script or notebook in Python (or equivalent).

5. **Commit & Push**
   Stage, commit, and push your solution and required output files (`encrypted.txt`, `gym_health_data.csv`, saved plots/results) to your forked repository. Keep **`.key`** in `.gitignore` and **do not push `.key`**.

   ```bash
   git add Your_Name
   git commit -m "Add solution by Your_Name"
   git push origin main
   ```

6. **Open a Pull Request**
   Go to the original repository on GitHub and open a Pull Request from your fork's `main` branch.

## Submission Guidelines

* **Do not modify** `question_paper.md`, `lipsum.txt`, or any other participant's folder.
* **Work on `main` only:** Do not create extra branches.
* **Ignore `.key`:** Ensure `.key` (along with cache/venv files) is listed in `.gitignore` and never committed or pushed.
* **Upload output files:** Commit and push `encrypted.txt`, `gym_health_data.csv`, and any .
* **No hardcoded input:** Read the input directly from `lipsum.txt`.
